import { useState, useEffect } from "react";
import React from "react";

function Counter(){
    const [count, setCount] = useState(0);


  // GET count
  const fetchCount = async () => {
    const res = await fetch("http://localhost:8080/count");
    const data = await res.json();
    setCount(data);
  };

  // INCREMENT
  const increment = async () => {
    const res = await fetch("http://localhost:8080/increment", {
      method: "POST",
    });
    const data = await res.json();
    setCount(data);
  };

  // DECREMENT
  const decrement = async () => {
    const res = await fetch("http://localhost:8080/decrement", {
      method: "POST",
    });
    const data = await res.json();
    setCount(data);
  };

  // RESET
  const reset = async () => {
    const res = await fetch("http://localhost:8080/reset", {
      method: "POST",
    });
    const data = await res.json();
    setCount(data);
  };

  useEffect(() => {
    fetchCount();
  }, []);


    return(
        <div style={{ textAlign : "center"}}>
            <h1> Count: {count} </h1>
            <button onClick={increment}>Increment +</button><br/>
            <button onClick={decrement}>Decrement -</button><br/>
            <button onClick={reset}>Reset</button>
        </div>
    )

}

export default Counter;