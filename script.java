let seven = document.getElementById("seven");
let input = document.getElementById("placeholder");
seven.addEventListener("click", function(){
    input.value+="7";
})

let eight = document.getElementById("eight");
eight.addEventListener("click", function(){
    input.value+="8";
})

let add = document.getElementById("add");
add.addEventListener("click", function(){
    input.value+="+";
})

let nine =document.getElementById("nine");
nine.addEventListener("click",function(){
    input.value+="9";
})
let six = document.getElementById("six");
six.addEventListener("click", function(){
    input.value+="6";
})

let five = document.getElementById("five");
five.addEventListener("click", function(){
    input.value+="5";
})


let four = document.getElementById("four");
four.addEventListener("click", function(){
    input.value+="4";
})

let multiply= document.getElementById("multiply");
multiply.addEventListener("click", function(){
    input.value+="*";
})

let one = document.getElementById("one");
one.addEventListener("click", function(){
    input.value+="1";
})

let two = document.getElementById("two");
two.addEventListener("click", function(){
    input.value+="2";
})

let three = document.getElementById("three");
three.addEventListener("click", function(){
    input.value+="3";
})

let substract= document.getElementById("substract");
substract.addEventListener("click", function(){
    input.value+="-";
})

let xero = document.getElementById("xero");
xero.addEventListener("click", function(){
    input.value+="0";
})
let point = document.getElementById("point");
point.addEventListener("click", function(){
    input.value+="/";
})
let divide = document.getElementById("division");
divide.addEventListener("click", function(){
    input.value="";
})

let equal = document.getElementById("equal");
equal.addEventListener("click", function(){
     input.value = eval(input.value);
     
})

