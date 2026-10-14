package com.acme.finance.revrec.billing.billingdigest;

/** One step of the primary billing digest calculation. */
public interface PrimaryBillingDigestStep {
    String describe();

    double adjust(PrimaryBillingDigest item, double value);
}
