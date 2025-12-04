/** @type {import('tailwindcss').Config} */
export default {
  content: [
    './src/main/resources/**/*.{html,js}', // Adjust to your file locations
      // './**/*.{html,js,jsx,ts,tsx}',  // If you use JSX/TSX files anywhere
  ],
  theme: {
    extend: {},
  },
 plugins: [],
  darkMode: "class",   // must be "class"
}



