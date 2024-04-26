function dameTuFuerzaPegaso() {


    let nombre = document.getElementById("txtNombre").value;
    let dia = document.getElementById("txtDia").value;
    let mes = document.getElementById("txtMes").value;

    let ruta = "http://localhost:8080/saludoZodiaco/api/zodiaco/caballero?nombre="
            + nombre + "&mes=" + mes + "&dia=" + dia;

    fetch(ruta)
            .then(function (response) {
                return response.json();
            }).then(function (response) {
        alert(response.result);
        Swal.fire("Ok", response.result, "Info");
    });
}