package com.acme.finance.taxops.taxreturn.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxReturnBaselineAdjuster(double step) implements TaxReturnBaselineStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxReturnBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
