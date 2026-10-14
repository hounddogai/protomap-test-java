package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxReturnVarianceAdjuster(double step) implements TaxReturnVarianceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxReturnVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
