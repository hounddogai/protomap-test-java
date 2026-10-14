package com.acme.finance.regreport.template.estimate;

public record MinimumAdaptiveTemplateEstimateAdjuster(double minimum) implements AdaptiveTemplateEstimateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveTemplateEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
