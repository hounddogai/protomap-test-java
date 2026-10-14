package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedReceiptEstimateAdjuster(
        Registry flags,
        String flag,
        double percent) implements ReceiptEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ReceiptEstimate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
