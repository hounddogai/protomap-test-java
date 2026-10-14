package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackWithholdingSlotAdjuster(double step) implements FallbackWithholdingSlotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackWithholdingSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
