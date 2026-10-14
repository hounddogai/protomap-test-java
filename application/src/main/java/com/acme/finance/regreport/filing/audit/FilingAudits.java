package com.acme.finance.regreport.filing.audit;

public final class FilingAudits {
    private FilingAudits() {}

    /** Starts a filing audit in status open. */
    public static FilingAudit newFilingAudit(String code, String name) {
        return new FilingAudit(code, name, "", "", 0, "", FilingAuditStatus.OPEN);
    }
}
