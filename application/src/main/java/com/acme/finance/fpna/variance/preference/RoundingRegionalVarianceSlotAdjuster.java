package com.acme.finance.fpna.variance.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalVarianceSlotAdjuster(double step) implements RegionalVarianceSlotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalVarianceSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
