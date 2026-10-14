package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingProvisionSummaryAdjuster(double step) implements ProvisionSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ProvisionSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
