package com.acme.finance.leasing.remeasurement.proposal;

public record MinimumRemeasurementTemplateAdjuster(double minimum) implements RemeasurementTemplateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RemeasurementTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
