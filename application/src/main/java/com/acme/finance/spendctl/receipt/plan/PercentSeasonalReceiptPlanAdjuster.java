package com.acme.finance.spendctl.receipt.plan;

public record PercentSeasonalReceiptPlanAdjuster(double percent) implements SeasonalReceiptPlanAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalReceiptPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
