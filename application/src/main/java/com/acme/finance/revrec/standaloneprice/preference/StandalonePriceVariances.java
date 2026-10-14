package com.acme.finance.revrec.standaloneprice.preference;

public final class StandalonePriceVariances {
    private StandalonePriceVariances() {}

    /** Starts a standalone price variance in status planned. */
    public static StandalonePriceVariance newStandalonePriceVariance(String code, String label) {
        return new StandalonePriceVariance(code, label, "", 0, 0, 0, 0, StandalonePriceVarianceStatus.PLANNED);
    }
}
