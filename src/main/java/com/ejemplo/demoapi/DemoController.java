package com.ejemplo.demoapi;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

    @GetMapping
    public Map<String, String> getDemo() {
        return Map.of("mensaje", "Se utilizó el método GET");
    }

    @PostMapping
    public Map<String, String> postDemo() {
        return Map.of("mensaje", "Se utilizó el método POST");
    }

    @PutMapping
    public Map<String, String> putDemo() {
        return Map.of("mensaje", "Se utilizó el método PUT");
    }

    @DeleteMapping
    public Map<String, String> deleteDemo() {
        return Map.of("mensaje", "Se utilizó el método DELETE");
    }
}
