package com.acme.finance.leasing.amortization.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record AmortizationOverrideEndsAtRangeRule(int min, int max) implements AmortizationOverrideRule {
    @Override
    public List<String> check(AmortizationOverride item) {
        int value = item.getEndsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ends at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ends at %s is above %s", value, max));
        }
        return problems;
    }
}
