package com.acme.finance.cashmgmt.liquidity.allocation;

public record BatchedLiquidityReservationApprovalLimitOffsetAdjuster(
        double weight) implements BatchedLiquidityReservationModifier {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(BatchedLiquidityReservation item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
