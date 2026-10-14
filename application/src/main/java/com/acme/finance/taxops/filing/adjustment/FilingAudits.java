package com.acme.finance.taxops.filing.adjustment;

public final class FilingAudits {
    private FilingAudits() {}

    /** Starts a filing audit in status new. */
    public static FilingAudit newFilingAudit(String code, String title) {
        return new FilingAudit(code, title, "", "", 0, FilingAuditStatus.NEW);
    }
}
