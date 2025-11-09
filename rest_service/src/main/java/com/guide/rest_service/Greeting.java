package com.guide.rest_service;

/**
 * RECORD: Java 14+ feature for data classes
 * - Automatic constructor, getters, equals, hashCode, toString
 * - Immutable data structure
 * - Perfect for REST API response objects

 * Jackson automatically converts this to JSON:
 * { "id": 1, "content": "Hello, World!" }
 */

public record Greeting(Long id ,String content) {}
// ↑ This one line replaces 50+ lines of boilerplate code!
