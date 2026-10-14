package com.acme.finance.regreport.submission.milestone;

public record CapSubmissionMilestoneAdjuster(double cap) implements SubmissionMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SubmissionMilestone item, double value) {
        return Math.min(value, cap);
    }
}
