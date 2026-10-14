package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingProvisionSegmentAdjuster(double step) implements ProvisionSegmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ProvisionSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
