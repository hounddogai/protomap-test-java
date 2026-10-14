package com.acme.finance.credit.creditline.group;

/** One step of the credit line quota calculation. */
public interface CreditLineQuotaModifier {
    String describe();

    double adjust(CreditLineQuota item, double value);
}
