package com.acme.finance.regreport.filing.estimate;

public record FilingBatchGraceDaysOffsetAdjuster(double weight) implements FilingBatchStep {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(FilingBatch item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
