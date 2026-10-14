package com.acme.finance.regreport.submission.milestone;

public record PercentSubmissionMilestoneAdjuster(double percent) implements SubmissionMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SubmissionMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
