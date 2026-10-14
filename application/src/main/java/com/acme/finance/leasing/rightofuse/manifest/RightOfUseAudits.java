package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;

public final class RightOfUseAudits {
    private RightOfUseAudits() {}

    /** Starts a right of use audit in status proposed. */
    public static RightOfUseAudit newRightOfUseAudit(String code, String name) {
        return new RightOfUseAudit(
                code,
                name,
                false,
                "",
                0,
                false,
                new ArrayList<>(),
                0,
                "",
                RightOfUseAuditStatus.PROPOSED);
    }
}
