package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedLiquidityReservationAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedLiquidityReservationModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedLiquidityReservation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
