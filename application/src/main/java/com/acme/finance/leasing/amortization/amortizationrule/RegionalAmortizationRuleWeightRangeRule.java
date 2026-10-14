package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.ArrayList;
import java.util.List;

public record RegionalAmortizationRuleWeightRangeRule(double min, double max) implements RegionalAmortizationRuleRule {
    @Override
    public List<String> check(RegionalAmortizationRule item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
