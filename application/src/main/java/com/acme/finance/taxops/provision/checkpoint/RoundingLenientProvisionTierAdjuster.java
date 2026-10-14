package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientProvisionTierAdjuster(double step) implements LenientProvisionTierFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientProvisionTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
