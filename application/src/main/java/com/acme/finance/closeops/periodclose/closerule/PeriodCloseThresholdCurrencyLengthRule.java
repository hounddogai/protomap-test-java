package com.acme.finance.closeops.periodclose.closerule;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseThresholdCurrencyLengthRule(int maxLength) implements PeriodCloseThresholdRule {
    @Override
    public List<String> check(PeriodCloseThreshold item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
