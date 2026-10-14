package com.acme.finance.cashmgmt.liquidity.allocation;

public record MinimumLiquidityReservationAdjuster(double minimum) implements LiquidityReservationModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LiquidityReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
