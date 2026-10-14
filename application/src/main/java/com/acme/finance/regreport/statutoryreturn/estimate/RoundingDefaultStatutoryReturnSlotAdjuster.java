package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultStatutoryReturnSlotAdjuster(double step) implements DefaultStatutoryReturnSlotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultStatutoryReturnSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
