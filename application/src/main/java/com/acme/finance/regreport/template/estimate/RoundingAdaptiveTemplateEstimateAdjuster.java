package com.acme.finance.regreport.template.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveTemplateEstimateAdjuster(double step) implements AdaptiveTemplateEstimateFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveTemplateEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
