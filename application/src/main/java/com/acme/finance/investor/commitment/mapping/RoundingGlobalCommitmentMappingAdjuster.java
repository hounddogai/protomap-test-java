package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalCommitmentMappingAdjuster(double step) implements GlobalCommitmentMappingStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalCommitmentMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
