package com.acme.finance.leasing.rightofuse.useplan;

import java.util.HashMap;

public final class LegacyRightOfUseAudits {
    private LegacyRightOfUseAudits() {}

    /** Starts a legacy right of use audit in status open. */
    public static LegacyRightOfUseAudit newLegacyRightOfUseAudit(String code, String label) {
        return new LegacyRightOfUseAudit(
                code,
                label,
                "",
                new HashMap<>(),
                "",
                0,
                0,
                false,
                0.0,
                0,
                "",
                LegacyRightOfUseAuditStatus.OPEN);
    }
}
