package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotBundleAdjuster(double step) implements TaxLotBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
