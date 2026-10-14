package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;

public record ManualAmortizationDigestAttemptsRangeRule(int min, int max) implements ManualAmortizationDigestRule {
    @Override
    public List<String> check(ManualAmortizationDigest item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
