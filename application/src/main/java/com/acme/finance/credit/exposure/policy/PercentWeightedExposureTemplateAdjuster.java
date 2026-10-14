package com.acme.finance.credit.exposure.policy;

public record PercentWeightedExposureTemplateAdjuster(double percent) implements WeightedExposureTemplateFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedExposureTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
