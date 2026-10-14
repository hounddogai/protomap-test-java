package com.acme.finance.leasing.remeasurement.window;

public record PercentRemeasurementWindowAdjuster(double percent) implements RemeasurementWindowModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
