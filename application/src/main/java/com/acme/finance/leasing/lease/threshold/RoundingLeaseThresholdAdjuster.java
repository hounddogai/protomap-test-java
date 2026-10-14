package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseThresholdAdjuster(double step) implements LeaseThresholdStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
