package com.acme.finance.investor.fund.tier;

public record MinimumBatchedFundPlanAdjuster(double minimum) implements BatchedFundPlanFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedFundPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
