package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingProvisionSummaryAdjuster(double step) implements RollingProvisionSummaryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingProvisionSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
