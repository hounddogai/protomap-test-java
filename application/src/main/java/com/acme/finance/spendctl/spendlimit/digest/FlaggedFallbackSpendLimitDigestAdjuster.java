package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackSpendLimitDigestAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackSpendLimitDigestStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackSpendLimitDigest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
