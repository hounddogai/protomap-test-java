package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryRightOfUseQuotaAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryRightOfUseQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryRightOfUseQuota item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
