package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCashPositionDigestAdjuster(
        Registry flags,
        String flag,
        double percent) implements CashPositionDigestFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CashPositionDigest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
