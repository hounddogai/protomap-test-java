package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotLedgerAdjuster(double step) implements TaxLotLedgerStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
