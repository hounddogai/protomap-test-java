package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLiquidityReservationAdjuster(double step) implements LiquidityReservationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LiquidityReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
