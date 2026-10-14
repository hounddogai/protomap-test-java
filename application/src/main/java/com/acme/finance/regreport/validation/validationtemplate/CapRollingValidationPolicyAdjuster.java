package com.acme.finance.regreport.validation.validationtemplate;

public record CapRollingValidationPolicyAdjuster(double cap) implements RollingValidationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingValidationPolicy item, double value) {
        return Math.min(value, cap);
    }
}
