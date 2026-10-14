package com.acme.finance.taxops.taxreturn.summary;

public final class TaxReturnSummaries {
    private TaxReturnSummaries() {}

    /** Starts a tax return summary in status requested. */
    public static TaxReturnSummary newTaxReturnSummary(String code, String label) {
        return new TaxReturnSummary(code, label, 0.0, 0, 0, 0, "", TaxReturnSummaryStatus.REQUESTED);
    }
}
