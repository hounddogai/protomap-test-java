package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedScheduleLedgerAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedScheduleLedgerFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedScheduleLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
