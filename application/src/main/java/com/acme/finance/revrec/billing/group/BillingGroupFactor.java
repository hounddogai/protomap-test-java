package com.acme.finance.revrec.billing.group;

/** One step of the billing group calculation. */
public interface BillingGroupFactor {
    String describe();

    double adjust(BillingGroup item, double value);
}
