package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalProvisionReviewAdjuster(double step) implements RegionalProvisionReviewStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalProvisionReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
