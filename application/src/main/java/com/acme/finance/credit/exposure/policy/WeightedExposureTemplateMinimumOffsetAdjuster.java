package com.acme.finance.credit.exposure.policy;

public record WeightedExposureTemplateMinimumOffsetAdjuster(double weight) implements WeightedExposureTemplateFactor {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(WeightedExposureTemplate item, double value) {
        return value + item.getMinimum() * weight;
    }
}
