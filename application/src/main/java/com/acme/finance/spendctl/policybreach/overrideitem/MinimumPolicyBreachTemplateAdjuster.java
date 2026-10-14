package com.acme.finance.spendctl.policybreach.overrideitem;

public record MinimumPolicyBreachTemplateAdjuster(double minimum) implements PolicyBreachTemplateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PolicyBreachTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
