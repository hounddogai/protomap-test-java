package com.acme.finance.taxops.taxlot.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotVarianceAdjuster(double step) implements TaxLotVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
