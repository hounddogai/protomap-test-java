package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record GlobalAmortizationOverrideWeightRangeRule(
        double min,
        double max) implements GlobalAmortizationOverrideRule {
    @Override
    public List<String> check(GlobalAmortizationOverride item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
