package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.flags.Registry;

public record FlaggedReceiptBaselineAdjuster(
        Registry flags,
        String flag,
        double percent) implements ReceiptBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ReceiptBaseline item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
