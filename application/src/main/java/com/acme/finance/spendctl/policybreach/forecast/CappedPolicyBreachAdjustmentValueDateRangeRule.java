package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public record CappedPolicyBreachAdjustmentValueDateRangeRule(
        int min,
        int max) implements CappedPolicyBreachAdjustmentRule {
    @Override
    public List<String> check(CappedPolicyBreachAdjustment item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
