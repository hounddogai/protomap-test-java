package com.acme.finance.closeops.periodclose.claim;

public record PeriodCloseClaimFloorValueOffsetAdjuster(double weight) implements PeriodCloseClaimModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseClaim item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
