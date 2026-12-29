// ===============================
// Address Card Selection
// ===============================

const addressCards = document.querySelectorAll(".address-card");

const nameField = document.getElementById("name");
const phoneField = document.getElementById("phone");
const addressField = document.getElementById("address");
const landmarkField = document.getElementById("landmark");

addressCards.forEach(card => {

    card.addEventListener("click", () => {

        // Remove selection from every card

        addressCards.forEach(c => {
            c.classList.remove("selected");
        });

        // Highlight selected card

        card.classList.add("selected");

        // Auto Fill

        const name =
            card.querySelector(".customer-name").innerText;

        const phone =
            card.querySelector(".phone").innerText;

        const address =
            card.querySelector(".address-text").innerText;

        const landmark =
            card.querySelector(".landmark").innerText;

        nameField.value = name;
        phoneField.value = phone;
        addressField.value = address;
        landmarkField.value = landmark;

    });

});


// ===============================
// Add New Address
// ===============================

const addBtn =
document.getElementById("addAddressBtn");

addBtn.addEventListener("click",()=>{

    addressCards.forEach(c=>{
        c.classList.remove("selected");
    });

    nameField.value="";
    phoneField.value="";
    addressField.value="";
    landmarkField.value="";

    nameField.focus();

});