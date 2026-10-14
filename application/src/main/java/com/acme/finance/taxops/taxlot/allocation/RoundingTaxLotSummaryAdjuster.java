package com.acme.finance.taxops.taxlot.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotSummaryAdjuster(double step) implements TaxLotSummaryModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
