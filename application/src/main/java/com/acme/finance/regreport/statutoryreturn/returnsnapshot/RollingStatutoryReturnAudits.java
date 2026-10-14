package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

public final class RollingStatutoryReturnAudits {
    private RollingStatutoryReturnAudits() {}

    /** Starts a rolling statutory return audit in status proposed. */
    public static RollingStatutoryReturnAudit newRollingStatutoryReturnAudit(String code, String title) {
        return new RollingStatutoryReturnAudit(
                code,
                title,
                0.0,
                0,
                0.0,
                0,
                0,
                "",
                RollingStatutoryReturnAuditStatus.PROPOSED);
    }
}
