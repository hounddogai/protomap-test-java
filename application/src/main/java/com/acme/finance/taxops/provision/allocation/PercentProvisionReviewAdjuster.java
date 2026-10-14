package com.acme.finance.taxops.provision.allocation;

public record PercentProvisionReviewAdjuster(double percent) implements ProvisionReviewStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ProvisionReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
