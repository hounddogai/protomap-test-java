package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;

public final class GlobalAllocationAudits {
    private GlobalAllocationAudits() {}

    /** Starts a global allocation audit in status created. */
    public static GlobalAllocationAudit newGlobalAllocationAudit(String code, String title) {
        return new GlobalAllocationAudit(
                code,
                title,
                "",
                0,
                "",
                "",
                0,
                new ArrayList<>(),
                "",
                0,
                GlobalAllocationAuditStatus.CREATED);
    }
}
