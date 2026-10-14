package com.acme.finance.regreport.template.policy;

public record CapRollingTemplatePolicyAdjuster(double cap) implements RollingTemplatePolicyFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingTemplatePolicy item, double value) {
        return Math.min(value, cap);
    }
}
