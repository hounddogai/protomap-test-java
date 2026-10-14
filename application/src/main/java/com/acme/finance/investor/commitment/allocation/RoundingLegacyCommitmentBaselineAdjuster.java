package com.acme.finance.investor.commitment.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyCommitmentBaselineAdjuster(double step) implements LegacyCommitmentBaselineModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyCommitmentBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
