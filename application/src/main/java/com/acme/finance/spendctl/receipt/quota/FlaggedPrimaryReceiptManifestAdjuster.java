package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryReceiptManifestAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryReceiptManifestStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryReceiptManifest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
