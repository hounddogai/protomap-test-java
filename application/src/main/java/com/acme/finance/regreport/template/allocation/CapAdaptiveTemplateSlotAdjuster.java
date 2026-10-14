package com.acme.finance.regreport.template.allocation;

public record CapAdaptiveTemplateSlotAdjuster(double cap) implements AdaptiveTemplateSlotAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveTemplateSlot item, double value) {
        return Math.min(value, cap);
    }
}
