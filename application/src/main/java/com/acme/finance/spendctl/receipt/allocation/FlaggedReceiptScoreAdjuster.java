package com.acme.finance.spendctl.receipt.allocation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedReceiptScoreAdjuster(Registry flags, String flag, double percent) implements ReceiptScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ReceiptScore item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
