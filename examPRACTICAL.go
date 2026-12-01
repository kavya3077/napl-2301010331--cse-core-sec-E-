package main

import "fmt"

type Book struct {
	Title  string
	Price  float64
	Copies int
}

func (k Book) TotalValue() float64 {
	return k.Price * float64(k.Copies)
}

func (k *Book) ApplyDiscount(percent float64) {
	k.Price = k.Price - (k.Price * percent / 100)
}

func main() {
	var copies1, copies2 int

	fmt.Print("Enter copies of French book: ")
	fmt.Scan(&copies1)

	fmt.Print("Enter copies of Japanese book: ")
	fmt.Scan(&copies2)

	k1 := Book{"French", 800, 3}
	k2 := Book{"Japanese", 250, 5}

	fmt.Println(" French Book Total Value:", k1.TotalValue())
	fmt.Println("Japanese Book Total Value:", k2.TotalValue())

	k1.ApplyDiscount(10)

	fmt.Println("New Price:", k1.Price)
	fmt.Println("New Total Value:", k1.TotalValue())
}
