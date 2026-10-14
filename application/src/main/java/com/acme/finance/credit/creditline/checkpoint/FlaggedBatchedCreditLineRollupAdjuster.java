package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedCreditLineRollupAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedCreditLineRollupStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedCreditLineRollup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
