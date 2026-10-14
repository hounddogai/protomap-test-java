package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedScheduleLedgerAdjuster(double step) implements BatchedScheduleLedgerFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedScheduleLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
