package com.acme.finance.revrec.billing.quota;

/** One step of the billing quota calculation. */
public interface BillingQuotaAdjuster {
    String describe();

    double adjust(BillingQuota item, double value);
}
