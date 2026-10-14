package com.acme.finance.taxops.taxlot.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotEntryAdjuster(double step) implements TaxLotEntryAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
