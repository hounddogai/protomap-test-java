package com.acme.finance.regreport.template.profile;

public record CapTemplateRollupAdjuster(double cap) implements TemplateRollupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateRollup item, double value) {
        return Math.min(value, cap);
    }
}
