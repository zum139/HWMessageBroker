package org.springTest.dto;

import java.util.List;

public record ReaderDto(Long id, String name, Integer age, String email, List<String> bookNames) {
}
