package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRenewalGroupAdjuster(double step) implements RenewalGroupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RenewalGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
