package com.acme.finance.regreport.filing.estimate;

public record FilingRecordRateOffsetAdjuster(double weight) implements FilingRecordAdjuster {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(FilingRecord item, double value) {
        return value + item.getRate() * weight;
    }
}
