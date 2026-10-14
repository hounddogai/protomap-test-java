package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxReturnCycleAdjuster(double step) implements TaxReturnCycleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxReturnCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
