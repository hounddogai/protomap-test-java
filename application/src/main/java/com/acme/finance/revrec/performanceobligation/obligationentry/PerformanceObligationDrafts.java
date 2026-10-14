package com.acme.finance.revrec.performanceobligation.obligationentry;

public final class PerformanceObligationDrafts {
    private PerformanceObligationDrafts() {}

    /** Starts a performance obligation draft in status new. */
    public static PerformanceObligationDraft newPerformanceObligationDraft(String code, String name) {
        return new PerformanceObligationDraft(code, name, 0, 0, "", PerformanceObligationDraftStatus.NEW);
    }
}
