package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingProvisionTierAdjuster(double step) implements ProvisionTierAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ProvisionTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
