package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledRenewalAssignmentAdjuster(double step) implements ScheduledRenewalAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledRenewalAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
