package com.acme.finance.leasing.amortization.variance;

import java.util.ArrayList;
import java.util.List;

public record LenientAmortizationClaimFxRateRangeRule(double min, double max) implements LenientAmortizationClaimRule {
    @Override
    public List<String> check(LenientAmortizationClaim item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
