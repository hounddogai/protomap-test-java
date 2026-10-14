package com.acme.finance.revrec.billing.checkpoint;

/** One step of the billing milestone calculation. */
public interface BillingMilestoneAdjuster {
    String describe();

    double adjust(BillingMilestone item, double value);
}
