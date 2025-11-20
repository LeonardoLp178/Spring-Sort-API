package com.example.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.RequestCadena;
import com.example.service.SortService;

@RestController
@RequestMapping("/api/sort")
public class SortController {

    private final SortService service;
    public SortController(SortService service) {
        this.service = service;
    }
private int[] convertirCadena(RequestCadena request) {
    String[] partes = request.getCadena().split(",");
    int[] numeros = new int[partes.length];
    for (int i = 0; i < partes.length; i++) {
        try {
            numeros[i] = Integer.parseInt(partes[i].trim());
        } catch (Exception e) {
            numeros[i] = 0;
        }
    }
    return numeros;
}

    @PostMapping("/burbuja")
    public int[] bubbleSort(@RequestBody RequestCadena request){
        return service.bubbleSort(convertirCadena(request));
    }
    @PostMapping("/insertion")
    public int[] insertionSort(@RequestBody RequestCadena request){
        return service.insertionSort(convertirCadena(request));
    }
    @PostMapping("/selection")
    public int[] selectionSort(@RequestBody RequestCadena request){
        return service.selectionSort(convertirCadena(request));
    }
}
