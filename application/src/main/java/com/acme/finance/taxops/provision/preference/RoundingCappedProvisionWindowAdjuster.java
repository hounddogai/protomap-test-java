package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedProvisionWindowAdjuster(double step) implements CappedProvisionWindowAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedProvisionWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
