package com.acme.finance.regreport.template.audit;

public record CapTemplateMappingAdjuster(double cap) implements TemplateMappingModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateMapping item, double value) {
        return Math.min(value, cap);
    }
}
