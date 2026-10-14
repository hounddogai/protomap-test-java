package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseMappingRequiredNameRule(String message) implements PeriodCloseMappingRule {
    @Override
    public List<String> check(PeriodCloseMapping item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
