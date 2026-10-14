package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTieredPoolBudgetAdjuster(
        Registry flags,
        String flag,
        double percent) implements TieredPoolBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TieredPoolBudget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
