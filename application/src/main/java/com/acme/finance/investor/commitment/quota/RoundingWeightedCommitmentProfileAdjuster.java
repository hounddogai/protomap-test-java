package com.acme.finance.investor.commitment.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedCommitmentProfileAdjuster(double step) implements WeightedCommitmentProfileFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedCommitmentProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
