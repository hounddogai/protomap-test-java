package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDistributionMappingAdjuster(double step) implements DistributionMappingModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DistributionMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
