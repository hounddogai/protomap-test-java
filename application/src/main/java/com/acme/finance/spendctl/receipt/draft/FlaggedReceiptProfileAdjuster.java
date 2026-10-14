package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedReceiptProfileAdjuster(
        Registry flags,
        String flag,
        double percent) implements ReceiptProfileFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ReceiptProfile item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
