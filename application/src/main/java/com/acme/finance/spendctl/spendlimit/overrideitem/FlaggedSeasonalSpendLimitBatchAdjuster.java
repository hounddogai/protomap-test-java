package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSeasonalSpendLimitBatchAdjuster(
        Registry flags,
        String flag,
        double percent) implements SeasonalSpendLimitBatchModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SeasonalSpendLimitBatch item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
