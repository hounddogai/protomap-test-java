package com.acme.finance.regreport.template.plan;

public record MinimumTemplatePlanAdjuster(double minimum) implements TemplatePlanModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TemplatePlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
