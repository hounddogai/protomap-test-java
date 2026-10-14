package com.acme.finance.leasing.amortization.amortizationdraft;

public final class RegionalAmortizationDrafts {
    private RegionalAmortizationDrafts() {}

    /** Starts a regional amortization draft in status planned. */
    public static RegionalAmortizationDraft newRegionalAmortizationDraft(String code, String title) {
        return new RegionalAmortizationDraft(
                code,
                title,
                "",
                "",
                "",
                0.0,
                0,
                0,
                0,
                RegionalAmortizationDraftStatus.PLANNED);
    }
}
