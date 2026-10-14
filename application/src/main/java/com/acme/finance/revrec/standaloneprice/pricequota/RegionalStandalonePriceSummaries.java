package com.acme.finance.revrec.standaloneprice.pricequota;

public final class RegionalStandalonePriceSummaries {
    private RegionalStandalonePriceSummaries() {}

    /** Starts a regional standalone price summary in status draft. */
    public static RegionalStandalonePriceSummary newRegionalStandalonePriceSummary(String code, String label) {
        return new RegionalStandalonePriceSummary(
                code,
                label,
                false,
                0.0,
                0.0,
                0,
                "",
                0,
                0,
                "",
                "",
                RegionalStandalonePriceSummaryStatus.DRAFT);
    }
}
