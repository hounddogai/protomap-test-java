package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedReceiptCheckpointAdjuster(
        Registry flags,
        String flag,
        double percent) implements ReceiptCheckpointStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ReceiptCheckpoint item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
