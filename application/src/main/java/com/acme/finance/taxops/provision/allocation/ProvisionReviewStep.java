package com.acme.finance.taxops.provision.allocation;

/** One step of the provision review calculation. */
public interface ProvisionReviewStep {
    String describe();

    double adjust(ProvisionReview item, double value);
}
