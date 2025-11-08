function confirmarEliminacion(event) {
    event.preventDefault(); // Previene el comportamiento por defecto del enlace
    const url = event.currentTarget.getAttribute('href');

    Swal.fire({
        title: '¿Estás seguro?',
        text: "¡Esta acción no se puede deshacer!",
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#2E8B57',
        cancelButtonColor: '#d33',
        confirmButtonText: 'Sí, eliminar',
        cancelButtonText: 'Cancelar',
        customClass: {
            popup: 'sweet-alert-custom'
        }
    }).then((result) => {
        if (result.isConfirmed) {
            // Redirige a la url de eliminación
            window.location.href = url;
        }
    });
}