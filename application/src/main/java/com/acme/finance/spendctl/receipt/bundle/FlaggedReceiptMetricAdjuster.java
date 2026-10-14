package com.acme.finance.spendctl.receipt.bundle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedReceiptMetricAdjuster(
        Registry flags,
        String flag,
        double percent) implements ReceiptMetricModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ReceiptMetric item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
