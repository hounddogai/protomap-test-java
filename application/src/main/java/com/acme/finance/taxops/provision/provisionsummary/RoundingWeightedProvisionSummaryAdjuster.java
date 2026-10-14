package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedProvisionSummaryAdjuster(double step) implements WeightedProvisionSummaryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedProvisionSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
