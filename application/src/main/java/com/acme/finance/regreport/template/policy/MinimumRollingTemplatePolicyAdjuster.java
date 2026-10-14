package com.acme.finance.regreport.template.policy;

public record MinimumRollingTemplatePolicyAdjuster(double minimum) implements RollingTemplatePolicyFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingTemplatePolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
