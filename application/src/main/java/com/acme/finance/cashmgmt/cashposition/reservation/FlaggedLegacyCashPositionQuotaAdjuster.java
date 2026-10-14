package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyCashPositionQuotaAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyCashPositionQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyCashPositionQuota item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
