package com.acme.finance.regreport.filing.metric;

public record ScheduledFilingLedgerLimitOffsetAdjuster(double weight) implements ScheduledFilingLedgerStep {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(ScheduledFilingLedger item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
