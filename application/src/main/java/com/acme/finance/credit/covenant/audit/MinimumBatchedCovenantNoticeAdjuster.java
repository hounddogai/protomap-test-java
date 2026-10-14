package com.acme.finance.credit.covenant.audit;

public record MinimumBatchedCovenantNoticeAdjuster(double minimum) implements BatchedCovenantNoticeStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedCovenantNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
