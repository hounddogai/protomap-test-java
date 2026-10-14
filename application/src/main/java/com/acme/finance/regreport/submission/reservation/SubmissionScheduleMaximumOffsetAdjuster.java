package com.acme.finance.regreport.submission.reservation;

public record SubmissionScheduleMaximumOffsetAdjuster(double weight) implements SubmissionScheduleFactor {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(SubmissionSchedule item, double value) {
        return value + item.getMaximum() * weight;
    }
}
