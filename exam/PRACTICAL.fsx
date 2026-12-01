
let applyTwice operation number =
    operation (operation number)

let triple x =
    x * 3

let answer1 = applyTwice triple 5
printfn "Result: %d" answer1

let add first second =
    first + second

let addTen number =
    add 10 number

let values = [1; 2; 3]
let answer2 = values |> List.map addTen

printfn "After Adding 10: %A" answer2

let values2 = [1 .. 6]

let answer3 =
    values2
    |> List.filter (fun n -> n % 2 = 1)
    |> List.map (fun n -> n * n)
    |> List.sum

printfn "Final Sum: %d" answer3
