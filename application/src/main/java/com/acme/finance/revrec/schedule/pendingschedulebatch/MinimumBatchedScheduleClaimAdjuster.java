package com.acme.finance.revrec.schedule.pendingschedulebatch;

public record MinimumBatchedScheduleClaimAdjuster(double minimum) implements BatchedScheduleClaimFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedScheduleClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
