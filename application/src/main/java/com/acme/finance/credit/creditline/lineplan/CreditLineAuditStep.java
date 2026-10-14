package com.acme.finance.credit.creditline.lineplan;

/** One step of the credit line audit calculation. */
public interface CreditLineAuditStep {
    String describe();

    double adjust(CreditLineAudit item, double value);
}
