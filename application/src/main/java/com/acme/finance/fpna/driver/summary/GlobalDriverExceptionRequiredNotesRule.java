package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public record GlobalDriverExceptionRequiredNotesRule(String message) implements GlobalDriverExceptionRule {
    @Override
    public List<String> check(GlobalDriverException item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
