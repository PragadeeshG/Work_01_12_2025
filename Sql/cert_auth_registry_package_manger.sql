create table if not exists cert_auth_registry_package_manger(
cert_type varchar(255) not null,
packages_listed varchar(255) null,
file_format varchar(255) null,
yaml_validated varchar(255) null,
example_chart varchar(255) null,
generate_name varchar(255) null,
last_deployed varchar(255) null,
revision Integer null,
test_suite varchar(255) null,
notes varchar(255) null,
status varchar(255) null,
constraint cert_auth_registry_package_manger_pk primary key(cert_type));