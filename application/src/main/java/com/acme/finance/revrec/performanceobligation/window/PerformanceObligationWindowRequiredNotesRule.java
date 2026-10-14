package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationWindowRequiredNotesRule(String message) implements PerformanceObligationWindowRule {
    @Override
    public List<String> check(PerformanceObligationWindow item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
