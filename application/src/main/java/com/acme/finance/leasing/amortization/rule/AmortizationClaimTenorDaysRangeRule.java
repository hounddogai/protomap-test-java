package com.acme.finance.leasing.amortization.rule;

import java.util.ArrayList;
import java.util.List;

public record AmortizationClaimTenorDaysRangeRule(int min, int max) implements AmortizationClaimRule {
    @Override
    public List<String> check(AmortizationClaim item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
