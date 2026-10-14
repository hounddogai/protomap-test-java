package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRenewalNoticeAdjuster(
        Registry flags,
        String flag,
        double percent) implements RenewalNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RenewalNotice item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
