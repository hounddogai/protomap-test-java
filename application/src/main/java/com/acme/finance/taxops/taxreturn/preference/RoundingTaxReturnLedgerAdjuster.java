package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxReturnLedgerAdjuster(double step) implements TaxReturnLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxReturnLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
