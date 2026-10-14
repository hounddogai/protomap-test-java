package com.acme.finance.investor.commitment.cycle;

public record PercentPrimaryCommitmentScheduleAdjuster(double percent) implements PrimaryCommitmentScheduleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryCommitmentSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
