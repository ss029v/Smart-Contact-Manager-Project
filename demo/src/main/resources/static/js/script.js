    // change page theme working
        let currentTheme = getTheme();
        
        document.addEventListener("DOMContentLoaded", ()=>{
            changeTheme(); //
        });

        //initial
        // changeTheme();  // jab page load hoga tab chalega ye function

        // ToDO
        function changeTheme() {
        changePageTheme(currentTheme,currentTheme);   

        //set to web page 
            document.querySelector("html").classList.add(currentTheme);  
            // html ke under jitnhi bhi class hogi uske under ek our class add krenge
            // agar dark hai to dark add hoga otherwisw light
            
            // set the listener to change theme button
                    const themeToggleButton = document.querySelector("#theme-toggle");  // button id value
            
                    
            
                    
                    
                    themeToggleButton.addEventListener('click', (event)=> {
                 
                        const oldtheme=currentTheme;   // suppose current theme is dark 

                    if(currentTheme=="dark") {// dark==dark
                    // theme is light
                    currentTheme="light";   // currenttheme is know light
                    }   else{
                    // theme is dark
                    currentTheme="dark";
                }
                changePageTheme(currentTheme,oldtheme);
        }); 
        }
        // set theme local Storage
            function setTheme(theme) {
                
                localStorage.setItem("theme",theme);
            }
        // get theme from local storages
        function getTheme() {
                let theme = localStorage.getItem("theme");
                //  if(theme)return theme;
                //  else return "light";

                return theme ? theme: "light";
        }
        
        function changePageTheme(theme, oldtheme){
        // local storage me update karenge
                    setTheme(currentTheme);    // CT :-  light  but OT:- dark

                    // remove current theme
                    document.querySelector("html").classList.remove(oldtheme); // remove dark theme
                    
                    //set current theme
                    document.querySelector("html").classList.add(theme); // add current theme (light)
                
                    // Update button text after theme change
                    document.
                    querySelector("#theme-toggle")
                    .querySelector("span").textContent = currentTheme === "light" ? "dark" : "light";              
            
        }
        // change page theme end
    

    // // Initialize theme from localStorage or system default
    // let currentTheme = getTheme();

    // document.addEventListener("DOMContentLoaded", () => {
    //     initializeTheme(); // Initialize theme and setup event listener on page load
    // });
        
    // function initializeTheme()  {
    //     // previously named as changeTheme

    //     applyTheme(currentTheme, currentTheme); // Initially apply the current theme
    //     //previously named as changePageTheme

    //     const themeToggleButton = document.querySelector("#theme-toggle");

    //     // Handle button click to toggle theme
    //     themeToggleButton.addEventListener('click', () => {
    //         const oldTheme = currentTheme;

    //         // Toggle theme state
    //         currentTheme = (currentTheme === "dark") ? "light" : "dark";

    //         // Apply the changed theme
    //         applyTheme(currentTheme, oldTheme);
    //         //previously named as changePageTheme
    //     });
    // }

    // // Save theme to localStorage
    // function setTheme(theme) {
    //     localStorage.setItem("theme", theme);
    // }

    // // Retrieve theme from localStorage or default to 'light'
    // function getTheme() {
    //     const storedTheme = localStorage.getItem("theme");
    //     return storedTheme ? storedTheme : "light";
    // }

    // // Apply theme: update DOM and button text
    // function applyTheme(newTheme, oldTheme) {
    //    // previously named as changePageTheme
    
    //     setTheme(newTheme); // Persist theme

    //     const htmlElement = document.documentElement;

    //     // Remove old theme class and add new theme class to <html>
    //     if (oldTheme && htmlElement.classList.contains(oldTheme)) {
    //         htmlElement.classList.remove(oldTheme);
    //     }
    //     htmlElement.classList.add(newTheme);

    //     // Update toggle button text to indicate what theme will be switched to
    //     const themeToggleButton = document.querySelector("#theme-toggle");
    //     if (themeToggleButton) {
    //         const toggleSpan = themeToggleButton.querySelector("span");
    //         if (toggleSpan) {
    //             toggleSpan.textContent = newTheme === "light" ? "dark" : "light";
    //         }
    //     }

    
    // }

