package com.acme.finance.regreport.validation.reservation;

public record PercentValidationBatchAdjuster(double percent) implements ValidationBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
