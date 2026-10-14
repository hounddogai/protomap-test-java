package com.acme.finance.taxops.provision.provisionexception;

public record MinimumRegionalProvisionReviewAdjuster(double minimum) implements RegionalProvisionReviewStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalProvisionReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
