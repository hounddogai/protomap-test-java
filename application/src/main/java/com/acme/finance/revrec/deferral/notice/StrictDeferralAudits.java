package com.acme.finance.revrec.deferral.notice;

public final class StrictDeferralAudits {
    private StrictDeferralAudits() {}

    /** Starts a strict deferral audit in status proposed. */
    public static StrictDeferralAudit newStrictDeferralAudit(String code, String label) {
        return new StrictDeferralAudit(code, label, "", 0, 0, StrictDeferralAuditStatus.PROPOSED);
    }
}
