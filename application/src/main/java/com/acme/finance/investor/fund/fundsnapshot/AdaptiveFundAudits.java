package com.acme.finance.investor.fund.fundsnapshot;

public final class AdaptiveFundAudits {
    private AdaptiveFundAudits() {}

    /** Starts a adaptive fund audit in status idle. */
    public static AdaptiveFundAudit newAdaptiveFundAudit(String code, String name) {
        return new AdaptiveFundAudit(code, name, 0, 0, "", 0, 0, AdaptiveFundAuditStatus.IDLE);
    }
}
