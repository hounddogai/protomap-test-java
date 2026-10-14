package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingTaxLotCycleAdjuster(double step) implements PendingTaxLotCycleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingTaxLotCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
