package com.acme.finance.regreport.filing.ledger;

public record PercentManualFilingMetricAdjuster(double percent) implements ManualFilingMetricModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualFilingMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
