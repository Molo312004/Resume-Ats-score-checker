create table job_roles(
	id INT auto_increment primary key,
    role_name varchar(255) unique not null,
    description text
);