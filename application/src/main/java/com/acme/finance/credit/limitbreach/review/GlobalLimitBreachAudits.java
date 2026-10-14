package com.acme.finance.credit.limitbreach.review;

public final class GlobalLimitBreachAudits {
    private GlobalLimitBreachAudits() {}

    /** Starts a global limit breach audit in status requested. */
    public static GlobalLimitBreachAudit newGlobalLimitBreachAudit(String code, String name) {
        return new GlobalLimitBreachAudit(code, name, "", "", 0, GlobalLimitBreachAuditStatus.REQUESTED);
    }
}
