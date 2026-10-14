package com.acme.finance.cashmgmt.cashposition.draft;

public record LenientCashPositionPlanApprovalLimitOffsetAdjuster(
        double weight) implements LenientCashPositionPlanFactor {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(LenientCashPositionPlan item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
