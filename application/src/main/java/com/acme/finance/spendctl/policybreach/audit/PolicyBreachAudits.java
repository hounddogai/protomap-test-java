package com.acme.finance.spendctl.policybreach.audit;

public final class PolicyBreachAudits {
    private PolicyBreachAudits() {}

    /** Starts a policy breach audit in status new. */
    public static PolicyBreachAudit newPolicyBreachAudit(String code, String title) {
        return new PolicyBreachAudit(code, title, 0.0, 0, "", "", PolicyBreachAuditStatus.NEW);
    }
}
