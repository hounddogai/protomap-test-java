package com.acme.finance.revrec.billing.metric;

/** One step of the strict billing notice calculation. */
public interface StrictBillingNoticeStep {
    String describe();

    double adjust(StrictBillingNotice item, double value);
}
