package com.acme.finance.credit.covenant.template;

public record CapCovenantTemplateAdjuster(double cap) implements CovenantTemplateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CovenantTemplate item, double value) {
        return Math.min(value, cap);
    }
}
