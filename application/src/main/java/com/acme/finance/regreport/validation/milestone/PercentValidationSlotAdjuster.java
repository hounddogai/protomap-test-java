package com.acme.finance.regreport.validation.milestone;

public record PercentValidationSlotAdjuster(double percent) implements ValidationSlotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
