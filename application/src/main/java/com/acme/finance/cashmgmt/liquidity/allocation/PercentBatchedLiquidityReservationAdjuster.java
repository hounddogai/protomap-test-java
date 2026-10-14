package com.acme.finance.cashmgmt.liquidity.allocation;

public record PercentBatchedLiquidityReservationAdjuster(
        double percent) implements BatchedLiquidityReservationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedLiquidityReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
