package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryProvisionSegmentAdjuster(double step) implements PrimaryProvisionSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryProvisionSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
