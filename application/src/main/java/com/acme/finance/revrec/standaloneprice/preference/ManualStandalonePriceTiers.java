package com.acme.finance.revrec.standaloneprice.preference;

public final class ManualStandalonePriceTiers {
    private ManualStandalonePriceTiers() {}

    /** Starts a manual standalone price tier in status idle. */
    public static ManualStandalonePriceTier newManualStandalonePriceTier(String code, String title) {
        return new ManualStandalonePriceTier(code, title, 0.0, "", 0, ManualStandalonePriceTierStatus.IDLE);
    }
}
