package com.acme.finance.leasing.amortization.audit;

public final class AmortizationAudits {
    private AmortizationAudits() {}

    /** Starts a amortization audit in status new. */
    public static AmortizationAudit newAmortizationAudit(String code, String title) {
        return new AmortizationAudit(code, title, "", false, 0.0, "", AmortizationAuditStatus.NEW);
    }
}
