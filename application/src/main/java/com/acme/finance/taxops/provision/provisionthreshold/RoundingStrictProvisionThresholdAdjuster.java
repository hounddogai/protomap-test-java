package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictProvisionThresholdAdjuster(double step) implements StrictProvisionThresholdFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictProvisionThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
