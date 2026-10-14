package com.acme.finance.taxops.provision.provisionexception;

/** One step of the regional provision review calculation. */
public interface RegionalProvisionReviewStep {
    String describe();

    double adjust(RegionalProvisionReview item, double value);
}
