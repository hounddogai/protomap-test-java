package com.acme.finance.regreport.template.estimate;

public record MinimumTemplateTargetAdjuster(double minimum) implements TemplateTargetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TemplateTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
