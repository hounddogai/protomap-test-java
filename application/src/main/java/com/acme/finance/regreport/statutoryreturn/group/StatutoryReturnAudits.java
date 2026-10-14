package com.acme.finance.regreport.statutoryreturn.group;

public final class StatutoryReturnAudits {
    private StatutoryReturnAudits() {}

    /** Starts a statutory return audit in status idle. */
    public static StatutoryReturnAudit newStatutoryReturnAudit(String code, String title) {
        return new StatutoryReturnAudit(code, title, "", 0.0, 0.0, 0, 0.0, false, 0.0, StatutoryReturnAuditStatus.IDLE);
    }
}
