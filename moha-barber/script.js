// Menú móvil
const menu = document.querySelector(".menu");
const nav = document.querySelector(".navlinks");

function setMenu(open) {
    nav.classList.toggle("open", open);
    menu.setAttribute("aria-expanded", String(open));
}

menu.addEventListener("click", () => setMenu(!nav.classList.contains("open")));
nav.querySelectorAll("a").forEach(a => a.addEventListener("click", () => setMenu(false)));
document.addEventListener("keydown", e => {
    if (e.key === "Escape" && nav.classList.contains("open")) {
        setMenu(false);
        menu.focus();
    }
});
document.addEventListener("click", e => {
    if (!e.target.closest("header")) setMenu(false);
});

// El mapa se carga solo si el visitante lo pide (cookies de Google)
const mapa = document.querySelector("#mapa");
mapa.querySelector("button").addEventListener("click", () => {
    const frame = document.createElement("iframe");
    frame.title = "Mapa de Moha Barber Shop";
    frame.src = "https://www.google.com/maps?q=C%2F+Real+8,+28210+Valdemorillo,+Madrid&output=embed";
    mapa.replaceChildren(frame);
});
