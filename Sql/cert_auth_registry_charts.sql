create table if not exists cert_auth_registry_charts(
chart_code Integer not null,
cert_type varchar(255) null,
revision_updated char null,
current_revision Integer null,
status varchar(255) null,
app_version varchar(255) null,
install_code Integer null,
relative_dependencies Integer null,
desired_version varchar(255) null,
cart_repository Integer null,
build_conditions varchar(255) null,
local_installation_status varchar(255) null,
constraint cert_auth_registry_charts_pk primary key(chart_code));