package com.acme.finance.regreport.validation.reservation;

public record ValidationBatchScoreOffsetAdjuster(double weight) implements ValidationBatchAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(ValidationBatch item, double value) {
        return value + item.getScore() * weight;
    }
}
