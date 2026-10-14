package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAccrualManifestAdjuster(
        Registry flags,
        String flag,
        double percent) implements AccrualManifestAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AccrualManifest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
