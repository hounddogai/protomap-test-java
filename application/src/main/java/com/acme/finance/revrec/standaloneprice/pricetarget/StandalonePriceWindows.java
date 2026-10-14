package com.acme.finance.revrec.standaloneprice.pricetarget;

public final class StandalonePriceWindows {
    private StandalonePriceWindows() {}

    /** Starts a standalone price window in status requested. */
    public static StandalonePriceWindow newStandalonePriceWindow(String code, String label) {
        return new StandalonePriceWindow(
                code,
                label,
                "",
                "",
                0.0,
                0.0,
                0,
                0.0,
                "",
                "",
                StandalonePriceWindowStatus.REQUESTED);
    }
}
