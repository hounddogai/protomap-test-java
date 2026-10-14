package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public record TieredAmortizationClaimEndsAtRangeRule(int min, int max) implements TieredAmortizationClaimRule {
    @Override
    public List<String> check(TieredAmortizationClaim item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
