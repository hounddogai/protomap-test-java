package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredStatutoryReturnAllocationAdjuster(
        double step) implements TieredStatutoryReturnAllocationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredStatutoryReturnAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
