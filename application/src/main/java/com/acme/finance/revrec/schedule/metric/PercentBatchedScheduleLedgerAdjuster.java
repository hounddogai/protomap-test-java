package com.acme.finance.revrec.schedule.metric;

public record PercentBatchedScheduleLedgerAdjuster(double percent) implements BatchedScheduleLedgerFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedScheduleLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
