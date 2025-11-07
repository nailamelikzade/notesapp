document.addEventListener('DOMContentLoaded', function(){
    const cards = document.querySelectorAll('.card');
    cards.forEach((card, i)=>{
        card.style.animationDelay = `${i*0.1}s`;
    });
});
