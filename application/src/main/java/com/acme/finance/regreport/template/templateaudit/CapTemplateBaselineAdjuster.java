package com.acme.finance.regreport.template.templateaudit;

public record CapTemplateBaselineAdjuster(double cap) implements TemplateBaselineStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateBaseline item, double value) {
        return Math.min(value, cap);
    }
}
