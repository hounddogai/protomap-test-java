package com.acme.finance.spendctl.policybreach.overrideitem;

public record CapPolicyBreachTemplateAdjuster(double cap) implements PolicyBreachTemplateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachTemplate item, double value) {
        return Math.min(value, cap);
    }
}
