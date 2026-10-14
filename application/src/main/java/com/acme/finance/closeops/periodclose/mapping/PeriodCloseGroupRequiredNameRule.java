package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseGroupRequiredNameRule(String message) implements PeriodCloseGroupRule {
    @Override
    public List<String> check(PeriodCloseGroup item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
