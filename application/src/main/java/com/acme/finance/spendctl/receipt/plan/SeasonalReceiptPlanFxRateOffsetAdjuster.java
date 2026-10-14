package com.acme.finance.spendctl.receipt.plan;

public record SeasonalReceiptPlanFxRateOffsetAdjuster(double weight) implements SeasonalReceiptPlanAdjuster {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(SeasonalReceiptPlan item, double value) {
        return value + item.getFxRate() * weight;
    }
}
