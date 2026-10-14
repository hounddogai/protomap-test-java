package com.acme.finance.closeops.periodclose.closerule;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseThresholdRequiredCurrencyRule(String message) implements PeriodCloseThresholdRule {
    @Override
    public List<String> check(PeriodCloseThreshold item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
