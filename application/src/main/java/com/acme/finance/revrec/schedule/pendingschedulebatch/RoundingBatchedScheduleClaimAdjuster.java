package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedScheduleClaimAdjuster(double step) implements BatchedScheduleClaimFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedScheduleClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
