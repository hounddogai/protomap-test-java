package com.acme.finance.credit.exposure.policy;

public record MinimumWeightedExposureTemplateAdjuster(double minimum) implements WeightedExposureTemplateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedExposureTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
