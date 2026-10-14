package com.acme.finance.fpna.driver.variance;

public final class CappedDriverVariances {
    private CappedDriverVariances() {}

    /** Starts a capped driver variance in status planned. */
    public static CappedDriverVariance newCappedDriverVariance(String code, String label) {
        return new CappedDriverVariance(code, label, 0.0, "", "", 0.0, CappedDriverVarianceStatus.PLANNED);
    }
}
