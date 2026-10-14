package com.acme.finance.regreport.template.rule;

public record PercentWeightedTemplateBaselineAdjuster(double percent) implements WeightedTemplateBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedTemplateBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
