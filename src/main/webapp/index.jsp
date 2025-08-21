<!DOCTYPE html>
<html lang="pt-BR">
<head>
<meta charset="UTF-8" />
<title>Create Car</title>
</head>
<body>

<h2>Create Car</h2>

<form id="carForm">
  <label for="car-name">Car Name:</label>
  <input type="text" id="car-name" name="car-name" required />
  <button type="submit">Register</button>
</form>

<div id="message"></div>

<script>
  const form = document.getElementById('carForm');
  const messageDiv = document.getElementById('message');

  form.addEventListener('submit', async (event) => {
    event.preventDefault();
    messageDiv.textContent = 'Enviando...';

    const carName = document.getElementById('car-name').value;

    try {
      const response = await fetch('/create-car', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ "car-name": carName })
      });

      if (response.ok) {
        messageDiv.textContent = 'Carro registrado com sucesso!';
        form.reset();
      } else {
        messageDiv.textContent = 'Erro ao registrar o carro.';
      }
    } catch (error) {
      messageDiv.textContent = 'Falha na requisição: ' + error.message;
    }
  });
</script>

</body>
</html>