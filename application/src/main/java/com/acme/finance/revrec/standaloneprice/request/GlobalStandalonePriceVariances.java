package com.acme.finance.revrec.standaloneprice.request;

public final class GlobalStandalonePriceVariances {
    private GlobalStandalonePriceVariances() {}

    /** Starts a global standalone price variance in status requested. */
    public static GlobalStandalonePriceVariance newGlobalStandalonePriceVariance(String code, String label) {
        return new GlobalStandalonePriceVariance(
                code,
                label,
                0,
                "",
                0.0,
                0.0,
                0.0,
                0.0,
                GlobalStandalonePriceVarianceStatus.REQUESTED);
    }
}
