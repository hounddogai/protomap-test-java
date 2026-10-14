package com.acme.finance.leasing.amortization.draft;

public final class AmortizationDrafts {
    private AmortizationDrafts() {}

    /** Starts a amortization draft in status idle. */
    public static AmortizationDraft newAmortizationDraft(String code, String title) {
        return new AmortizationDraft(code, title, "", 0, 0.0, 0, 0, 0, AmortizationDraftStatus.IDLE);
    }
}
