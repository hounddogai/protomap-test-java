package com.acme.finance.credit.exposure.allocation;

public final class ExposureBundles {
    private ExposureBundles() {}

    /** Starts a exposure bundle in status planned. */
    public static ExposureBundle newExposureBundle(String code, String title) {
        return new ExposureBundle(code, title, 0.0, false, "", "", 0, "", "", 0.0, ExposureBundleStatus.PLANNED);
    }
}
