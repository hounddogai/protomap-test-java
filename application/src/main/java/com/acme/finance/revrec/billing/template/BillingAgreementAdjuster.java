package com.acme.finance.revrec.billing.template;

/** One step of the billing agreement calculation. */
public interface BillingAgreementAdjuster {
    String describe();

    double adjust(BillingAgreement item, double value);
}
