package com.acme.finance.taxops.provision.summary;

public record PercentStrictProvisionSummaryAdjuster(double percent) implements StrictProvisionSummaryStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictProvisionSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
