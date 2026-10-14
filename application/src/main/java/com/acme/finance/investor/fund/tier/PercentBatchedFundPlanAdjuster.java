package com.acme.finance.investor.fund.tier;

public record PercentBatchedFundPlanAdjuster(double percent) implements BatchedFundPlanFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedFundPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
