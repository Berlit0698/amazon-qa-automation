# Amazon QA Automation Challenge

## 📌 Descripción
Proyecto de automatización web usando:
- Java
- Selenium
- TestNG
- Maven
- Jenkins

El proyecto realiza:
✔ Búsqueda de productos en Amazon  
✔ Aplicación de filtros (si están disponibles)  
✔ Ordenamiento de resultados  
✔ Extracción de Top productos

---

## 🛠 Tecnologías

- Java 11
- Maven
- Selenium 4
- TestNG
- WebDriverManager

---

## ⚙️ Configuración del proyecto

### 1️⃣ Clonar repositorio
git clone https://github.com/TU_USUARIO/amazon-qa-automation.git

### 2️⃣ Instalar dependencias
mvn clean install

---

## ▶ Ejecutar pruebas

mvn test

---

## 🧪 Ejecutar con TestNG XML

mvn clean test -DsuiteXmlFile=testng.xml

---

## 🤖 Jenkins

El proyecto incluye Jenkinsfile para ejecución CI.

---

## 📧 Reporte

Se envía reporte por correo desde Jenkins usando Email Extension Plugin.

---

## ⚠ Notas

Amazon usa layout dinámico, por lo que algunos filtros pueden no aparecer dependiendo de región o sesión.
