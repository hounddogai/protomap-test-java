package com.acme.finance.closeops.reconciliation.agreement;

public final class ReconciliationTemplates {
    private ReconciliationTemplates() {}

    /** Starts a reconciliation template in status new. */
    public static ReconciliationTemplate newReconciliationTemplate(String code, String name) {
        return new ReconciliationTemplate(code, name, 0.0, false, 0.0, "", ReconciliationTemplateStatus.NEW);
    }
}
