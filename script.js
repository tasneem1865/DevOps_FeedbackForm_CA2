function validateForm(){

let name = document.getElementById("name").value.trim();
let email = document.getElementById("email").value.trim();
let mobile = document.getElementById("mobile").value.trim();
let department = document.getElementById("department").value;
let feedback = document.getElementById("feedback").value.trim();
let gender = document.querySelector('input[name="gender"]:checked');

// Name validation
if(name === ""){
alert("Name cannot be empty");
return false;
}

// Email validation 
if(!email.includes("@") || !email.includes(".")){
alert("Enter a valid email");
return false;
}

// Mobile validation 
if(mobile === "" || isNaN(mobile) || mobile.length < 10){
alert("Enter a valid mobile number");
return false;
}

// Gender validation
if(!gender){
alert("Please select gender");
return false;
}

// Department validation
if(department === ""){
alert("Please select department");
return false;
}

// Feedback validation 
let wordCount = feedback.split(/\s+/).filter(word => word.length > 0).length;

if(wordCount < 10){
alert("Feedback must contain at least 10 words");
return false;
}

// Success
alert("Feedback submitted successfully!");
return true;

}