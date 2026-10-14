package com.acme.finance.taxops.taxreturn.snapshot;

public final class PendingTaxReturnTemplates {
    private PendingTaxReturnTemplates() {}

    /** Starts a pending tax return template in status new. */
    public static PendingTaxReturnTemplate newPendingTaxReturnTemplate(String code, String title) {
        return new PendingTaxReturnTemplate(code, title, 0, 0.0, 0, PendingTaxReturnTemplateStatus.NEW);
    }
}
