package com.acme.finance.regreport.submission.budget;

public record SubmissionSlotUpdatedAtOffsetAdjuster(double weight) implements SubmissionSlotStep {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(SubmissionSlot item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
