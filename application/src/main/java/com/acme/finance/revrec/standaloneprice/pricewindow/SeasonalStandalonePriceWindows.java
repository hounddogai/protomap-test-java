package com.acme.finance.revrec.standaloneprice.pricewindow;

public final class SeasonalStandalonePriceWindows {
    private SeasonalStandalonePriceWindows() {}

    /** Starts a seasonal standalone price window in status idle. */
    public static SeasonalStandalonePriceWindow newSeasonalStandalonePriceWindow(String code, String title) {
        return new SeasonalStandalonePriceWindow(
                code,
                title,
                0.0,
                "",
                false,
                0,
                0,
                0.0,
                0,
                0.0,
                0,
                SeasonalStandalonePriceWindowStatus.IDLE);
    }
}
