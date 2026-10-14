package com.acme.finance.closeops.accrual.quota;

/** One step of the accrual quota calculation. */
public interface AccrualQuotaModifier {
    String describe();

    double adjust(AccrualQuota item, double value);
}
