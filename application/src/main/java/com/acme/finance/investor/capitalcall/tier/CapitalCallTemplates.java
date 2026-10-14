package com.acme.finance.investor.capitalcall.tier;

public final class CapitalCallTemplates {
    private CapitalCallTemplates() {}

    /** Starts a capital call template in status requested. */
    public static CapitalCallTemplate newCapitalCallTemplate(String code, String label) {
        return new CapitalCallTemplate(
                code,
                label,
                false,
                "",
                0,
                0.0,
                "",
                "",
                "",
                0.0,
                CapitalCallTemplateStatus.REQUESTED);
    }
}
