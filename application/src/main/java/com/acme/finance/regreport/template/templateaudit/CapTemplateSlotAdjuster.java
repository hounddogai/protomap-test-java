package com.acme.finance.regreport.template.templateaudit;

public record CapTemplateSlotAdjuster(double cap) implements TemplateSlotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateSlot item, double value) {
        return Math.min(value, cap);
    }
}
