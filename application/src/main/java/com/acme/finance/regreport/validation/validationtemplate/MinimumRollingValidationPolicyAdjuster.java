package com.acme.finance.regreport.validation.validationtemplate;

public record MinimumRollingValidationPolicyAdjuster(double minimum) implements RollingValidationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingValidationPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
