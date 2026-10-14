package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedLiquidityReservationAdjuster(double step) implements BatchedLiquidityReservationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedLiquidityReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
