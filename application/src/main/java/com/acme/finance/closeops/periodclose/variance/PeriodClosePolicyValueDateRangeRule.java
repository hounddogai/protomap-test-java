package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public record PeriodClosePolicyValueDateRangeRule(int min, int max) implements PeriodClosePolicyRule {
    @Override
    public List<String> check(PeriodClosePolicy item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
