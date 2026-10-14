package com.acme.finance.credit.exposure.overrideitem;

public record MinimumExposureTemplateAdjuster(double minimum) implements ExposureTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ExposureTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
