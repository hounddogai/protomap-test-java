package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public record DefaultPerformanceObligationMappingNotesLengthRule(
        int maxLength) implements DefaultPerformanceObligationMappingRule {
    @Override
    public List<String> check(DefaultPerformanceObligationMapping item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
