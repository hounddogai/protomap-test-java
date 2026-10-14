package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public record PeriodClosePolicyRequiredCodeRule(String message) implements PeriodClosePolicyRule {
    @Override
    public List<String> check(PeriodClosePolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
