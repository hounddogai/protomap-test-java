package com.acme.finance.taxops.filing.filingmanifest;

public record GlobalFilingBatchGraceDaysOffsetAdjuster(double weight) implements GlobalFilingBatchFactor {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(GlobalFilingBatch item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
