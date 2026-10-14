package com.acme.finance.regreport.template.plan;

public record MinimumTemplateEstimateAdjuster(double minimum) implements TemplateEstimateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TemplateEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
