package com.acme.finance.fpna.variance.preference;

public record MinimumRegionalVarianceSlotAdjuster(double minimum) implements RegionalVarianceSlotModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalVarianceSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
