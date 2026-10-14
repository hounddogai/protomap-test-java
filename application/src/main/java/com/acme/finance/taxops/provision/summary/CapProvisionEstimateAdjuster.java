package com.acme.finance.taxops.provision.summary;

public record CapProvisionEstimateAdjuster(double cap) implements ProvisionEstimateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ProvisionEstimate item, double value) {
        return Math.min(value, cap);
    }
}
