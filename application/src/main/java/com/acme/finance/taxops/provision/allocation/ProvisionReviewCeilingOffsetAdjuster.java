package com.acme.finance.taxops.provision.allocation;

public record ProvisionReviewCeilingOffsetAdjuster(double weight) implements ProvisionReviewStep {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(ProvisionReview item, double value) {
        return value + item.getCeiling() * weight;
    }
}
