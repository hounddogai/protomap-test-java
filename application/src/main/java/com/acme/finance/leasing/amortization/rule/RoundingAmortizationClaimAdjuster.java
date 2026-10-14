package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAmortizationClaimAdjuster(double step) implements AmortizationClaimFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AmortizationClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
