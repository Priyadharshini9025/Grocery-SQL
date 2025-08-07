-- 1: Create Database
create database GroceryDB;
use groceryDB;
-- 2.Create a table
create table groceries(
    id INT AUTO_INCREMENT PRIMARY KEY,
	name varchar(100),
    quantity int,
    unit varchar(20)
    );
    select * from groceries; 
drop database GroceryDB;




