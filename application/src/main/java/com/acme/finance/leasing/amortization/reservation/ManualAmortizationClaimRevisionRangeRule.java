package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public record ManualAmortizationClaimRevisionRangeRule(int min, int max) implements ManualAmortizationClaimRule {
    @Override
    public List<String> check(ManualAmortizationClaim item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
