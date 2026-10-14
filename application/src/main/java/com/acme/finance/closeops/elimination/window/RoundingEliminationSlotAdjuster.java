package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationSlotAdjuster(double step) implements EliminationSlotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
