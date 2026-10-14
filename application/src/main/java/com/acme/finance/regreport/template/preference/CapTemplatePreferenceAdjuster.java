package com.acme.finance.regreport.template.preference;

public record CapTemplatePreferenceAdjuster(double cap) implements TemplatePreferenceModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplatePreference item, double value) {
        return Math.min(value, cap);
    }
}
