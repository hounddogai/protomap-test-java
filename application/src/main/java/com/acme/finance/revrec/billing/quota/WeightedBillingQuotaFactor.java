package com.acme.finance.revrec.billing.quota;

/** One step of the weighted billing quota calculation. */
public interface WeightedBillingQuotaFactor {
    String describe();

    double adjust(WeightedBillingQuota item, double value);
}
