package com.acme.finance.leasing.amortization.variance;

import java.util.ArrayList;
import java.util.List;

public record LenientAmortizationClaimRevisionRangeRule(int min, int max) implements LenientAmortizationClaimRule {
    @Override
    public List<String> check(LenientAmortizationClaim item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
