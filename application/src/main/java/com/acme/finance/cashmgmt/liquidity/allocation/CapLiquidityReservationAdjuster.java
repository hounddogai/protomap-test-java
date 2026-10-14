package com.acme.finance.cashmgmt.liquidity.allocation;

public record CapLiquidityReservationAdjuster(double cap) implements LiquidityReservationModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LiquidityReservation item, double value) {
        return Math.min(value, cap);
    }
}
