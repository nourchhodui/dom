// getElementById (required by checkpoint)
const totalSpan = document.getElementById("total");

// querySelectorAll
const plusBtns = document.querySelectorAll(".fa-plus-circle");
const minusBtns = document.querySelectorAll(".fa-minus-circle");
const deleteBtns = document.querySelectorAll(".fa-trash-alt");
const likeBtns = document.querySelectorAll(".fa-heart");
const products = document.querySelectorAll(".card-body");

// Function to update total price
function updateTotal() {
  let total = 0;

  products.forEach(product => {
    const unitPrice = parseInt(
      product.querySelector(".unit-price").innerText
    );
    const quantity = parseInt(
      product.querySelector(".quantity").innerText
    );

    total += unitPrice * quantity;
  });

  totalSpan.innerText = total + " $";
}

// ➕ Increase quantity
plusBtns.forEach(btn => {
  btn.addEventListener("click", () => {
    const quantitySpan = btn.parentElement.querySelector(".quantity");
    quantitySpan.innerText = parseInt(quantitySpan.innerText) + 1;
    updateTotal();
  });
});

// ➖ Decrease quantity
minusBtns.forEach(btn => {
  btn.addEventListener("click", () => {
    const quantitySpan = btn.parentElement.querySelector(".quantity");
    if (parseInt(quantitySpan.innerText) > 0) {
      quantitySpan.innerText = parseInt(quantitySpan.innerText) - 1;
      updateTotal();
    }
  });
});

// 🗑 Delete product
deleteBtns.forEach(btn => {
  btn.addEventListener("click", () => {
    btn.closest(".card-body").remove();
    updateTotal();
  });
});

// ❤️ Like product
likeBtns.forEach(btn => {
  btn.addEventListener("click", () => {
    btn.classList.toggle("liked");
  });
});