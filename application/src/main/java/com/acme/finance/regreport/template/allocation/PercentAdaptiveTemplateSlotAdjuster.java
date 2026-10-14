package com.acme.finance.regreport.template.allocation;

public record PercentAdaptiveTemplateSlotAdjuster(double percent) implements AdaptiveTemplateSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveTemplateSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
