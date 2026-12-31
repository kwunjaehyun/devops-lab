create table if not exists memo (
    id         bigint generated always as identity primary key,
    text       varchar(500) not null,
    created_at timestamptz  not null default now()
);
