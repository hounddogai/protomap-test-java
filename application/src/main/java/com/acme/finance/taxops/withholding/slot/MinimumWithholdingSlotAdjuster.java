package com.acme.finance.taxops.withholding.slot;

public record MinimumWithholdingSlotAdjuster(double minimum) implements WithholdingSlotStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WithholdingSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
