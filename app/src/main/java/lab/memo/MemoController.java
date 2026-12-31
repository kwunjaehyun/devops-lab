package lab.memo;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MemoController {

    record Memo(long id, String text) {}
    record NewMemo(String text) {}

    private final JdbcClient jdbc;

    MemoController(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/api/memos")
    List<Memo> list() {
        return jdbc.sql("select id, text from memo order by id desc").query(Memo.class).list();
    }

    @PostMapping("/api/memos")
    @ResponseStatus(HttpStatus.CREATED)
    void add(@RequestBody NewMemo memo) {
        jdbc.sql("insert into memo(text) values (:text)").param("text", memo.text()).update();
    }

    // 지금 응답한 컨테이너가 누구인지 알려준다 (컨테이너의 호스트 이름 = 컨테이너 ID)
    @GetMapping("/api/whoami")
    Map<String, String> whoami() throws UnknownHostException {
        return Map.of("container", InetAddress.getLocalHost().getHostName());
    }
}
