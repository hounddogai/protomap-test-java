package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDistributionTemplateAdjuster(double step) implements DistributionTemplateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DistributionTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
