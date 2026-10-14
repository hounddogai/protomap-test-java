package com.acme.finance.cashmgmt.liquidity.allocation;

public record PercentLiquidityReservationAdjuster(double percent) implements LiquidityReservationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LiquidityReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
