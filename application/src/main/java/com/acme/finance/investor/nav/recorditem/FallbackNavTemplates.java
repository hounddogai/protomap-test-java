package com.acme.finance.investor.nav.recorditem;

public final class FallbackNavTemplates {
    private FallbackNavTemplates() {}

    /** Starts a fallback nav template in status new. */
    public static FallbackNavTemplate newFallbackNavTemplate(String code, String title) {
        return new FallbackNavTemplate(code, title, "", 0.0, "", 0, FallbackNavTemplateStatus.NEW);
    }
}
