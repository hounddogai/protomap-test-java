package com.acme.finance.revrec.deferral.audit;

public final class DeferralAudits {
    private DeferralAudits() {}

    /** Starts a deferral audit in status new. */
    public static DeferralAudit newDeferralAudit(String code, String title) {
        return new DeferralAudit(code, title, false, 0.0, "", DeferralAuditStatus.NEW);
    }
}
