package com.acme.finance.revrec.standaloneprice.pricewindow;

public final class StandalonePriceBaselines {
    private StandalonePriceBaselines() {}

    /** Starts a standalone price baseline in status open. */
    public static StandalonePriceBaseline newStandalonePriceBaseline(String code, String name) {
        return new StandalonePriceBaseline(
                code,
                name,
                "",
                "",
                "",
                "",
                0,
                "",
                0,
                "",
                "",
                StandalonePriceBaselineStatus.OPEN);
    }
}
