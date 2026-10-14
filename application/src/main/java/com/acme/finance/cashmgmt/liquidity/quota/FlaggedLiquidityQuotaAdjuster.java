package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLiquidityQuotaAdjuster(
        Registry flags,
        String flag,
        double percent) implements LiquidityQuotaFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LiquidityQuota item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
