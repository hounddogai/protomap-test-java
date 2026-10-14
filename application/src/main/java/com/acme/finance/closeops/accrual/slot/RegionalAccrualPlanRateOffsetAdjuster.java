package com.acme.finance.closeops.accrual.slot;

public record RegionalAccrualPlanRateOffsetAdjuster(double weight) implements RegionalAccrualPlanStep {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(RegionalAccrualPlan item, double value) {
        return value + item.getRate() * weight;
    }
}
