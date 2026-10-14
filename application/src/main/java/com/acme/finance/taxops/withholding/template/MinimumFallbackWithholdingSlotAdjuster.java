package com.acme.finance.taxops.withholding.template;

public record MinimumFallbackWithholdingSlotAdjuster(double minimum) implements FallbackWithholdingSlotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackWithholdingSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
