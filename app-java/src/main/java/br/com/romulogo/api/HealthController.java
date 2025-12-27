package br.com.romulogo.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicInteger;

@RestController
public class HealthController {

    private static final AtomicInteger COUNTER = new AtomicInteger(0);
    private static final int BUSY_EVERY = 30;

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        int current = COUNTER.incrementAndGet();

        if (current % BUSY_EVERY == 0) {
            return ResponseEntity
                    .status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("health is busy");
        }

        return ResponseEntity
                .ok("health is ok");
    }
}
