package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.ArrayList;
import java.util.List;

public record RegionalAmortizationRuleExpiresAtRangeRule(int min, int max) implements RegionalAmortizationRuleRule {
    @Override
    public List<String> check(RegionalAmortizationRule item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
