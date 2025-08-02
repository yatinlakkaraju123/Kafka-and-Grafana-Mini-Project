
import './App.css'

function App() {
  const emitEvent = (eventName:string) => {
    // Send a request to your Java server to emit an event
    fetch('http://localhost:9093/producer/event', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({ eventType:eventName,data:'this is test data' }),
    })
      .then(response => {
        if (!response.ok) {
          throw new Error('Failed to emit event');
        }
      })
      .catch(error => {
        console.error('Error emitting event:', error);
      });
  };

  const handleBuyCourseClick = () => {
    // Emit userClick event when the "Buy a course" button is clicked
    emitEvent('userClick');
  };
  const handleBuy = () => {
    // Emit userClick event when the "Buy a course" button is clicked
    emitEvent('userAnother');
  };
  return (
    <>
    <div className="">
      <button onClick={handleBuyCourseClick}>Click Me</button>
            <button onClick={handleBuy}>Click for another event</button>

    </div>
    </>
  )
}

export default App
