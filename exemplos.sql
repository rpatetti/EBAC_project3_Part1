-- Criar sequência para id
create sequence sq_cliente
start 1
increment 1
owned by tb_cliente.id;

-- Criar tabela com colunas correspondentes
create table tb_cliente (
    id bigint primary key default nextval('sq_cliente'),
    nome varchar(50) not null,
    cpf bigint not null,
    tel bigint not null,
    endereco varchar(50) not null,
    numero bigint not null,
    cidade varchar(50) not null,
    estado varchar(50) not null
);

-- Inserir dados (exemplo com todas as colunas)
insert into tb_cliente (nome, cpf, tel, endereco, numero, cidade, estado)
values ('Rodrigo', 102030, 999999999, 'Rua A', 123, 'CidadeX', 'EstadoY');

-- Verificar dados
select * from tb_cliente;
