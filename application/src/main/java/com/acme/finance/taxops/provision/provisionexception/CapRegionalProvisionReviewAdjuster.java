package com.acme.finance.taxops.provision.provisionexception;

public record CapRegionalProvisionReviewAdjuster(double cap) implements RegionalProvisionReviewStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalProvisionReview item, double value) {
        return Math.min(value, cap);
    }
}
