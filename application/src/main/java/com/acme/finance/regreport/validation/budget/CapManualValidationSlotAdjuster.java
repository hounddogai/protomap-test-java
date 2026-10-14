package com.acme.finance.regreport.validation.budget;

public record CapManualValidationSlotAdjuster(double cap) implements ManualValidationSlotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualValidationSlot item, double value) {
        return Math.min(value, cap);
    }
}
