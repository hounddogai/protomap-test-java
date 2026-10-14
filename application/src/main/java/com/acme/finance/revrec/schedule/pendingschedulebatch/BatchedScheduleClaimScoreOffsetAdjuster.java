package com.acme.finance.revrec.schedule.pendingschedulebatch;

public record BatchedScheduleClaimScoreOffsetAdjuster(double weight) implements BatchedScheduleClaimFactor {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(BatchedScheduleClaim item, double value) {
        return value + item.getScore() * weight;
    }
}
