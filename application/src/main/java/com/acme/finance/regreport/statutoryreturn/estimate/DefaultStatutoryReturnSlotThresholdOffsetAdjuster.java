package com.acme.finance.regreport.statutoryreturn.estimate;

public record DefaultStatutoryReturnSlotThresholdOffsetAdjuster(
        double weight) implements DefaultStatutoryReturnSlotFactor {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(DefaultStatutoryReturnSlot item, double value) {
        return value + item.getThreshold() * weight;
    }
}
