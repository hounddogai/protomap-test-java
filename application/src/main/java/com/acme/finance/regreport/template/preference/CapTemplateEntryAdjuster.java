package com.acme.finance.regreport.template.preference;

public record CapTemplateEntryAdjuster(double cap) implements TemplateEntryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateEntry item, double value) {
        return Math.min(value, cap);
    }
}
