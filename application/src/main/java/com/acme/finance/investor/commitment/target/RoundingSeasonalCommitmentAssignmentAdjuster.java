package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalCommitmentAssignmentAdjuster(
        double step) implements SeasonalCommitmentAssignmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalCommitmentAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
