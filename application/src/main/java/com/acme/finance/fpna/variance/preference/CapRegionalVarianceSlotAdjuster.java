package com.acme.finance.fpna.variance.preference;

public record CapRegionalVarianceSlotAdjuster(double cap) implements RegionalVarianceSlotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalVarianceSlot item, double value) {
        return Math.min(value, cap);
    }
}
