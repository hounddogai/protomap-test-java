package com.acme.finance.regreport.filing.snapshot;

/** One step of the batched filing audit calculation. */
public interface BatchedFilingAuditStep {
    String describe();

    double adjust(BatchedFilingAudit item, double value);
}
