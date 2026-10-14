package com.acme.finance.regreport.validation.reservation;

public record PercentValidationSnapshotAdjuster(double percent) implements ValidationSnapshotStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
