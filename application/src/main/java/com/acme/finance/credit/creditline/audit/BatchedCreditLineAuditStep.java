package com.acme.finance.credit.creditline.audit;

/** One step of the batched credit line audit calculation. */
public interface BatchedCreditLineAuditStep {
    String describe();

    double adjust(BatchedCreditLineAudit item, double value);
}
