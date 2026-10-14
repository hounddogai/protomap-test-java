package com.acme.finance.regreport.template.templateaudit;

public record MinimumTemplateBaselineAdjuster(double minimum) implements TemplateBaselineStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TemplateBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
