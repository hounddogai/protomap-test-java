package com.acme.finance.investor.nav.template;

public final class PrimaryNavTemplates {
    private PrimaryNavTemplates() {}

    /** Starts a primary nav template in status created. */
    public static PrimaryNavTemplate newPrimaryNavTemplate(String code, String title) {
        return new PrimaryNavTemplate(code, title, false, "", "", "", 0.0, "", PrimaryNavTemplateStatus.CREATED);
    }
}
