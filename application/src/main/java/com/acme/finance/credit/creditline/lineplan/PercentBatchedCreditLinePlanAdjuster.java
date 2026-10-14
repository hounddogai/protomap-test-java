package com.acme.finance.credit.creditline.lineplan;

public record PercentBatchedCreditLinePlanAdjuster(double percent) implements BatchedCreditLinePlanStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedCreditLinePlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
