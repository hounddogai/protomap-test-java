package com.acme.finance.regreport.statutoryreturn.variance;

public final class TieredStatutoryReturnVariances {
    private TieredStatutoryReturnVariances() {}

    /** Starts a tiered statutory return variance in status planned. */
    public static TieredStatutoryReturnVariance newTieredStatutoryReturnVariance(String code, String title) {
        return new TieredStatutoryReturnVariance(
                code,
                title,
                false,
                0,
                "",
                TieredStatutoryReturnVarianceStatus.PLANNED);
    }
}
