package com.acme.finance.revrec.billing.billingdigest;

/** One step of the manual billing policy calculation. */
public interface ManualBillingPolicyFactor {
    String describe();

    double adjust(ManualBillingPolicy item, double value);
}
