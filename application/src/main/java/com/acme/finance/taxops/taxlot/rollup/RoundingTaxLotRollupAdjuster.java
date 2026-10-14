package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotRollupAdjuster(double step) implements TaxLotRollupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
