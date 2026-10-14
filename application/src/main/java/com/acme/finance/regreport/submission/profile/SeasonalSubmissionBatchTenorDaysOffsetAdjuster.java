package com.acme.finance.regreport.submission.profile;

public record SeasonalSubmissionBatchTenorDaysOffsetAdjuster(double weight) implements SeasonalSubmissionBatchAdjuster {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(SeasonalSubmissionBatch item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
