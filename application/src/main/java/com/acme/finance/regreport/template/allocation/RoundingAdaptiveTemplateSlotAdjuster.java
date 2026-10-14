package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveTemplateSlotAdjuster(double step) implements AdaptiveTemplateSlotAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveTemplateSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
