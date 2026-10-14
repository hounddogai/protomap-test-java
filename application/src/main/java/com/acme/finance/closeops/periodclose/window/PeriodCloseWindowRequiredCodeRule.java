package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseWindowRequiredCodeRule(String message) implements PeriodCloseWindowRule {
    @Override
    public List<String> check(PeriodCloseWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
