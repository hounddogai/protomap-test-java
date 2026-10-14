package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalAccrualPlanAdjuster(double step) implements RegionalAccrualPlanStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalAccrualPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
