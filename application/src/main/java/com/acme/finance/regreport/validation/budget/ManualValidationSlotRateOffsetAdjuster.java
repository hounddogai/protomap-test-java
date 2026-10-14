package com.acme.finance.regreport.validation.budget;

public record ManualValidationSlotRateOffsetAdjuster(double weight) implements ManualValidationSlotModifier {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(ManualValidationSlot item, double value) {
        return value + item.getRate() * weight;
    }
}
