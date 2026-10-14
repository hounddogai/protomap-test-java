package com.acme.finance.credit.covenant.rule;

public final class CovenantAudits {
    private CovenantAudits() {}

    /** Starts a covenant audit in status new. */
    public static CovenantAudit newCovenantAudit(String code, String name) {
        return new CovenantAudit(code, name, "", 0, 0, 0.0, 0.0, false, CovenantAuditStatus.NEW);
    }
}
