package com.acme.finance.spendctl.receipt.plan;

public record CapSeasonalReceiptPlanAdjuster(double cap) implements SeasonalReceiptPlanAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalReceiptPlan item, double value) {
        return Math.min(value, cap);
    }
}
