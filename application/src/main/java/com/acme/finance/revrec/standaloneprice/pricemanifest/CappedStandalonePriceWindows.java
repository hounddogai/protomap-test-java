package com.acme.finance.revrec.standaloneprice.pricemanifest;

public final class CappedStandalonePriceWindows {
    private CappedStandalonePriceWindows() {}

    /** Starts a capped standalone price window in status proposed. */
    public static CappedStandalonePriceWindow newCappedStandalonePriceWindow(String code, String label) {
        return new CappedStandalonePriceWindow(code, label, 0, 0, 0, 0, CappedStandalonePriceWindowStatus.PROPOSED);
    }
}
