package com.acme.finance.taxops.taxreturn.preference;

public record TaxReturnLedgerEndsAtOffsetAdjuster(double weight) implements TaxReturnLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(TaxReturnLedger item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
