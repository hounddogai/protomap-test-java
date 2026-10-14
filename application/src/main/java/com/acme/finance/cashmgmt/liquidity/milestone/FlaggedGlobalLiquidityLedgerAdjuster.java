package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.flags.Registry;

public record FlaggedGlobalLiquidityLedgerAdjuster(
        Registry flags,
        String flag,
        double percent) implements GlobalLiquidityLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(GlobalLiquidityLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
