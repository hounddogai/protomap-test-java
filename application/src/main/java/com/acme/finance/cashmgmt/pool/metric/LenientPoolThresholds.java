package com.acme.finance.cashmgmt.pool.metric;

public final class LenientPoolThresholds {
    private LenientPoolThresholds() {}

    /** Starts a lenient pool threshold in status planned. */
    public static LenientPoolThreshold newLenientPoolThreshold(String code, String label) {
        return new LenientPoolThreshold(
                code,
                label,
                0.0,
                "",
                0,
                "",
                0,
                0,
                "",
                "",
                0.0,
                LenientPoolThresholdStatus.PLANNED);
    }
}
