package com.acme.finance.closeops.periodclose.rollup;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseTemplateRequiredCodeRule(String message) implements PeriodCloseTemplateRule {
    @Override
    public List<String> check(PeriodCloseTemplate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
