package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryCommitmentScheduleAdjuster(double step) implements PrimaryCommitmentScheduleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryCommitmentSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
