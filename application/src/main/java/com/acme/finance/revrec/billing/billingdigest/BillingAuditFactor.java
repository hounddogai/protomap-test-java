package com.acme.finance.revrec.billing.billingdigest;

/** One step of the billing audit calculation. */
public interface BillingAuditFactor {
    String describe();

    double adjust(BillingAudit item, double value);
}
