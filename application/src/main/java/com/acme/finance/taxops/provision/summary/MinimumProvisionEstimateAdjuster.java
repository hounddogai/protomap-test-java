package com.acme.finance.taxops.provision.summary;

public record MinimumProvisionEstimateAdjuster(double minimum) implements ProvisionEstimateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ProvisionEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
