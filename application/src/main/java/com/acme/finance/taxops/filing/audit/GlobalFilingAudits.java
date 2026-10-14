package com.acme.finance.taxops.filing.audit;

public final class GlobalFilingAudits {
    private GlobalFilingAudits() {}

    /** Starts a global filing audit in status planned. */
    public static GlobalFilingAudit newGlobalFilingAudit(String code, String label) {
        return new GlobalFilingAudit(code, label, "", 0.0, 0, "", false, 0, "", 0.0, GlobalFilingAuditStatus.PLANNED);
    }
}
