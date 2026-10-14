package com.acme.finance.taxops.provision.provisionexception;

public record PercentPrimaryProvisionSegmentAdjuster(double percent) implements PrimaryProvisionSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryProvisionSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
