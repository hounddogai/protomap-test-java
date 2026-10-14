package com.acme.finance.taxops.provision.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredProvisionProfileAdjuster(double step) implements TieredProvisionProfileAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredProvisionProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
