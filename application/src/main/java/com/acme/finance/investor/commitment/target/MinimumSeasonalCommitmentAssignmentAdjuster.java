package com.acme.finance.investor.commitment.target;

public record MinimumSeasonalCommitmentAssignmentAdjuster(
        double minimum) implements SeasonalCommitmentAssignmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalCommitmentAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
