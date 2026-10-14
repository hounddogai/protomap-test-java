package com.acme.finance.fpna.allocation.allocationslot;

/** One step of the global allocation audit calculation. */
public interface GlobalAllocationAuditAdjuster {
    String describe();

    double adjust(GlobalAllocationAudit item, double value);
}
