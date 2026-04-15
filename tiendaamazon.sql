SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

DROP USER IF EXISTS 'tiendaamazonuser'@'localhost';

CREATE USER 'tiendaamazonuser'@'localhost' IDENTIFIED BY 'tiendaamazon';

-- -----------------------------------------------------
-- 2. SCHEMA tiendaamazon
-- -----------------------------------------------------
DROP SCHEMA IF EXISTS `tiendaamazon` ;
CREATE SCHEMA IF NOT EXISTS `tiendaamazon` DEFAULT CHARACTER SET utf8 ;
USE `tiendaamazon` ;

GRANT ALL PRIVILEGES ON `tiendaamazon`.* TO 'tiendaamazonuser'@'localhost';
FLUSH PRIVILEGES;

-- -----------------------------------------------------
-- 3. CREACIÓN DE TABLAS
-- -----------------------------------------------------

-- Tabla Cliente
CREATE TABLE IF NOT EXISTS `tiendaamazon`.`Cliente` (
  `noCliente` INT NOT NULL,
  `saldo` DOUBLE NULL,
  `limite` DOUBLE NULL,
  `descuento` FLOAT NULL,
  PRIMARY KEY (`noCliente`))
ENGINE = InnoDB;

-- Tabla Direccion
CREATE TABLE IF NOT EXISTS `tiendaamazon`.`Direccion` (
  `calle` VARCHAR(45) NULL,
  `colonia` VARCHAR(45) NULL,
  `ciudad` VARCHAR(45) NULL,
  `estado` VARCHAR(45) NULL,
  `Cliente_noCliente` INT NOT NULL,
  PRIMARY KEY (`Cliente_noCliente`),
  CONSTRAINT `fk_Direccion_Cliente`
    FOREIGN KEY (`Cliente_noCliente`)
    REFERENCES `tiendaamazon`.`Cliente` (`noCliente`))
ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `tiendaamazon`.`articulo` (
  `idarticulo` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(45) NOT NULL,
  `descripcion` VARCHAR(45) NULL,
  `existencias` INT NOT NULL,
  `precio` DOUBLE NOT NULL,
  PRIMARY KEY (`idarticulo`))
ENGINE = InnoDB;

-- Tabla Pedido
CREATE TABLE IF NOT EXISTS `tiendaamazon`.`Pedido` (
  `idPedido` INT NOT NULL,
  `fecha` DATE NULL,
  `hora` DATETIME NULL,
  `Cliente_noCliente` INT NOT NULL,
  PRIMARY KEY (`idPedido`),
  CONSTRAINT `fk_Pedido_Cliente1`
    FOREIGN KEY (`Cliente_noCliente`)
    REFERENCES `tiendaamazon`.`Cliente` (`noCliente`))
ENGINE = InnoDB;

-- Tabla Contiene (Relación Pedido - Articulo)
CREATE TABLE IF NOT EXISTS `tiendaamazon`.`Contiene` (
  `Pedido_idPedido` INT NOT NULL,
  `articulo_idarticulo` INT NOT NULL,
  `cantidad` INT NULL,
  PRIMARY KEY (`Pedido_idPedido`, `articulo_idarticulo`),
  CONSTRAINT `fk_Pedido_has_Articulo_Pedido1`
    FOREIGN KEY (`Pedido_idPedido`)
    REFERENCES `tiendaamazon`.`Pedido` (`idPedido`),
  CONSTRAINT `fk_Contiene_articulo`
    FOREIGN KEY (`articulo_idarticulo`)
    REFERENCES `tiendaamazon`.`articulo` (`idarticulo`))
ENGINE = InnoDB;

SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;