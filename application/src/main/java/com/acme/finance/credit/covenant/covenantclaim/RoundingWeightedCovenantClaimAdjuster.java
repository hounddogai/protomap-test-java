package com.acme.finance.credit.covenant.covenantclaim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedCovenantClaimAdjuster(double step) implements WeightedCovenantClaimModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedCovenantClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
