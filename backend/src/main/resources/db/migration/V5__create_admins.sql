-- deleted columns 'name' and 'surname' because there would be no concrete use for them.
-- email is a unique so nobody can register two times  the same, to avoid db conflicts.
-- the password hashing process produces a fixed 60 characters value.

CREATE TABLE admins(
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    email VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(60) NOT NULL,
    created_at TIMESTAMP NOT NULL
    );