package com.acme.finance.regreport.submission.milestone;

public record MinimumSubmissionMilestoneAdjuster(double minimum) implements SubmissionMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SubmissionMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
