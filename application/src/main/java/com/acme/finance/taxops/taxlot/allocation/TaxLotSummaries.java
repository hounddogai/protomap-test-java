package com.acme.finance.taxops.taxlot.allocation;

public final class TaxLotSummaries {
    private TaxLotSummaries() {}

    /** Starts a tax lot summary in status open. */
    public static TaxLotSummary newTaxLotSummary(String code, String label) {
        return new TaxLotSummary(code, label, "", false, 0.0, 0, 0.0, TaxLotSummaryStatus.OPEN);
    }
}
