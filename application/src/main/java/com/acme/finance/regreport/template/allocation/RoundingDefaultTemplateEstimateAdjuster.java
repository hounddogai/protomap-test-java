package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultTemplateEstimateAdjuster(double step) implements DefaultTemplateEstimateStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultTemplateEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
