package com.acme.finance.leasing.renewal.draft;

public final class RenewalTemplates {
    private RenewalTemplates() {}

    /** Starts a renewal template in status requested. */
    public static RenewalTemplate newRenewalTemplate(String code, String title) {
        return new RenewalTemplate(code, title, "", "", 0.0, "", RenewalTemplateStatus.REQUESTED);
    }
}
