package com.acme.finance.credit.exposure.snapshot;

public final class ExposurePlans {
    private ExposurePlans() {}

    /** Starts a exposure plan in status planned. */
    public static ExposurePlan newExposurePlan(String code, String title) {
        return new ExposurePlan(code, title, 0, "", "", 0.0, 0, "", "", 0.0, ExposurePlanStatus.PLANNED);
    }
}
