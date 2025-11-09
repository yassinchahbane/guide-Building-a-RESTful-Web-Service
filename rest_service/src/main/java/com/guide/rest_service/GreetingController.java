package com.guide.rest_service;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.concurrent.atomic.AtomicLong;

/**
 * @RestController = @Controller + @ResponseBody
 * - Marks this as a REST API controller (not MVC with HTML views)
 * - Automatically converts return objects to JSON
 * - No need for @ResponseBody on each method
 */
@RestController
public class GreetingController {

    /**
     * String template with %s placeholder
     * String.format() will replace %s with actual name
     * Example: String.format("Hello, %s!", "John") → "Hello, John!"
     */
    private static final String content = "Hello, %s!";

    /**
     * AtomicLong for thread-safe counter
     * - final: reference cannot change, but object's state CAN change
     * - Not static: each controller instance gets its own counter
     * - incrementAndGet() safely increments even with multiple requests
     */
    private final AtomicLong counter = new AtomicLong();

    /**
     * HTTP GET handler for /greeting endpoint
     * @RequestParam: extracts 'name' from URL query string
     * - URL: /greeting?name=John → name = "John"
     * - defaultValue: if no 'name' parameter, uses "World"

     * Flow:
     * 1. GET /greeting?name=Alice hits this method
     * 2. name = "Alice" (from URL parameter)
     * 3. counter increments (1, 2, 3...)
     * 4. String.format creates "Hello, Alice!"
     * 5. Returns Greeting object
     * 6. 🪄 Spring+Jackson auto-convert to JSON
     */
    @RequestMapping("/greeting")
    public Greeting greeting(@RequestParam(defaultValue = "World") String name) {
        // counter.incrementAndGet() → thread-safe ID generation
        // String.format(content, name) → "Hello, %s!" + name → "Hello, [name]!"
        return new Greeting(counter.incrementAndGet(), String.format(content, name));

    }
}