package com.acme.finance.fpna.allocation.window;

/** One step of the allocation audit calculation. */
public interface AllocationAuditStep {
    String describe();

    double adjust(AllocationAudit item, double value);
}
