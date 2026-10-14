package com.acme.finance.closeops.periodclose.rollup;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseTemplateRequiredNameRule(String message) implements PeriodCloseTemplateRule {
    @Override
    public List<String> check(PeriodCloseTemplate item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
