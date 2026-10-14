package com.acme.finance.credit.exposure.threshold;

public final class ExposureRollups {
    private ExposureRollups() {}

    /** Starts a exposure rollup in status planned. */
    public static ExposureRollup newExposureRollup(String code, String label) {
        return new ExposureRollup(code, label, false, 0, "", 0, 0, 0.0, 0.0, 0.0, ExposureRollupStatus.PLANNED);
    }
}
