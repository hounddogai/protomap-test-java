package com.acme.finance.regreport.filing.ledger;

public record CapManualFilingMetricAdjuster(double cap) implements ManualFilingMetricModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualFilingMetric item, double value) {
        return Math.min(value, cap);
    }
}
