package com.acme.finance.regreport.submission.milestone;

public record SubmissionMilestonePriorityOffsetAdjuster(double weight) implements SubmissionMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(SubmissionMilestone item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
