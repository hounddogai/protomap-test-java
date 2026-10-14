package com.acme.finance.fpna.allocation.window;

public final class AllocationAudits {
    private AllocationAudits() {}

    /** Starts a allocation audit in status requested. */
    public static AllocationAudit newAllocationAudit(String code, String title) {
        return new AllocationAudit(code, title, 0, 0.0, false, 0.0, 0, 0, "", AllocationAuditStatus.REQUESTED);
    }
}
