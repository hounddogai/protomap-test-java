package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseVarianceRequiredDescriptionRule(String message) implements PeriodCloseVarianceRule {
    @Override
    public List<String> check(PeriodCloseVariance item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
