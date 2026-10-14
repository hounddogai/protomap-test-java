package com.acme.finance.regreport.validation.milestone;

public record CapValidationSlotAdjuster(double cap) implements ValidationSlotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ValidationSlot item, double value) {
        return Math.min(value, cap);
    }
}
