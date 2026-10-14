package com.acme.finance.leasing.remeasurement.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRemeasurementTemplateAdjuster(double step) implements RemeasurementTemplateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RemeasurementTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
