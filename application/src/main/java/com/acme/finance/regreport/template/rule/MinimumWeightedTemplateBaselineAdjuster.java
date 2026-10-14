package com.acme.finance.regreport.template.rule;

public record MinimumWeightedTemplateBaselineAdjuster(double minimum) implements WeightedTemplateBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedTemplateBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
