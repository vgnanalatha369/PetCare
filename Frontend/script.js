
const API_URL = "http://localhost:8888/api/pets";

async function getPets() {

    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Failed to fetch pet details");
        }

        const pets = await response.json();

        const table = document.getElementById("petTable");

        table.innerHTML = "";

        if (pets.length === 0) {
            table.innerHTML = `
                <tr>
                    <td colspan="8">No pet details found</td>
                </tr>
            `;
            return;
        }

        pets.forEach(pet => {

            const row = document.createElement("tr");

            const values = [
                pet.petId,
                pet.petName,
                pet.petType,
                pet.breed,
                pet.age,
                pet.ownerName,
                pet.ownerPhone,
                pet.registrationDate
            ];

            values.forEach(value => {
                const cell = document.createElement("td");
                cell.textContent = value ?? "";
                row.appendChild(cell);
            });

            table.appendChild(row);
        });

    } catch (error) {

        document.getElementById("message").textContent =
            "Error connecting to backend: " + error.message;
    }
}

getPets();
