package com.acme.finance.revrec.schedule.pendingschedulebatch;

public record PercentBatchedScheduleClaimAdjuster(double percent) implements BatchedScheduleClaimFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedScheduleClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
