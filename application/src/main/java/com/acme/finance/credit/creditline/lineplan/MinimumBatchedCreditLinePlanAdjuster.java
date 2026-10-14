package com.acme.finance.credit.creditline.lineplan;

public record MinimumBatchedCreditLinePlanAdjuster(double minimum) implements BatchedCreditLinePlanStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedCreditLinePlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
