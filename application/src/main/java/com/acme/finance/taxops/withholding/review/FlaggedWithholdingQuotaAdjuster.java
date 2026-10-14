package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWithholdingQuotaAdjuster(
        Registry flags,
        String flag,
        double percent) implements WithholdingQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WithholdingQuota item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
