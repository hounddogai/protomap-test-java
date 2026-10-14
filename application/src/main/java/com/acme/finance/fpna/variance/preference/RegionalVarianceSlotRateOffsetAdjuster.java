package com.acme.finance.fpna.variance.preference;

public record RegionalVarianceSlotRateOffsetAdjuster(double weight) implements RegionalVarianceSlotModifier {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(RegionalVarianceSlot item, double value) {
        return value + item.getRate() * weight;
    }
}
