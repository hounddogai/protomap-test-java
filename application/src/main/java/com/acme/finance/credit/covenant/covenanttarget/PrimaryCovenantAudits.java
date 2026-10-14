package com.acme.finance.credit.covenant.covenanttarget;

import java.util.HashMap;

public final class PrimaryCovenantAudits {
    private PrimaryCovenantAudits() {}

    /** Starts a primary covenant audit in status requested. */
    public static PrimaryCovenantAudit newPrimaryCovenantAudit(String code, String label) {
        return new PrimaryCovenantAudit(
                code,
                label,
                0,
                new HashMap<>(),
                false,
                "",
                PrimaryCovenantAuditStatus.REQUESTED);
    }
}
