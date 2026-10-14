package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public record PeriodClosePolicyRequiredLabelRule(String message) implements PeriodClosePolicyRule {
    @Override
    public List<String> check(PeriodClosePolicy item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
