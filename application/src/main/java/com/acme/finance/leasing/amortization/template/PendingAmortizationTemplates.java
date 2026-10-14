package com.acme.finance.leasing.amortization.template;

public final class PendingAmortizationTemplates {
    private PendingAmortizationTemplates() {}

    /** Starts a pending amortization template in status draft. */
    public static PendingAmortizationTemplate newPendingAmortizationTemplate(String code, String title) {
        return new PendingAmortizationTemplate(code, title, 0.0, 0, 0.0, 0.0, PendingAmortizationTemplateStatus.DRAFT);
    }
}
