package com.acme.finance.taxops.provision.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingProvisionGroupAdjuster(double step) implements ProvisionGroupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ProvisionGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
