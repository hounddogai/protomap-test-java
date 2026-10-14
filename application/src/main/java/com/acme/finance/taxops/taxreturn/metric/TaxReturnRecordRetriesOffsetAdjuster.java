package com.acme.finance.taxops.taxreturn.metric;

public record TaxReturnRecordRetriesOffsetAdjuster(double weight) implements TaxReturnRecordFactor {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(TaxReturnRecord item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
