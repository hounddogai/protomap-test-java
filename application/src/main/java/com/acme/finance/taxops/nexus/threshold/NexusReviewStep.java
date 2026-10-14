package com.acme.finance.taxops.nexus.threshold;

/** One step of the nexus review calculation. */
public interface NexusReviewStep {
    String describe();

    double adjust(NexusReview item, double value);
}
