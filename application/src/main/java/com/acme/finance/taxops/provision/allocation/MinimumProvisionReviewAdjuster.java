package com.acme.finance.taxops.provision.allocation;

public record MinimumProvisionReviewAdjuster(double minimum) implements ProvisionReviewStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ProvisionReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
