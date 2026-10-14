package com.acme.finance.closeops.accrual.slot;

public record CapRegionalAccrualPlanAdjuster(double cap) implements RegionalAccrualPlanStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalAccrualPlan item, double value) {
        return Math.min(value, cap);
    }
}
