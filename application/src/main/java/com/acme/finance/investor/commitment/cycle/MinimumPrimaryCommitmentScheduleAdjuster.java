package com.acme.finance.investor.commitment.cycle;

public record MinimumPrimaryCommitmentScheduleAdjuster(double minimum) implements PrimaryCommitmentScheduleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryCommitmentSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
