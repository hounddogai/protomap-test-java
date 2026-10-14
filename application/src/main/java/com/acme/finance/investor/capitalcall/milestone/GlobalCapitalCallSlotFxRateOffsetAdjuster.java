package com.acme.finance.investor.capitalcall.milestone;

public record GlobalCapitalCallSlotFxRateOffsetAdjuster(double weight) implements GlobalCapitalCallSlotFactor {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(GlobalCapitalCallSlot item, double value) {
        return value + item.getFxRate() * weight;
    }
}
