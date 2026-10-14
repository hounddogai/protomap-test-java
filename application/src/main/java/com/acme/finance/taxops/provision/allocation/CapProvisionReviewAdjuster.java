package com.acme.finance.taxops.provision.allocation;

public record CapProvisionReviewAdjuster(double cap) implements ProvisionReviewStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ProvisionReview item, double value) {
        return Math.min(value, cap);
    }
}
