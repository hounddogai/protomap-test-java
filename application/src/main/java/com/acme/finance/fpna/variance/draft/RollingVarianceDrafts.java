package com.acme.finance.fpna.variance.draft;

public final class RollingVarianceDrafts {
    private RollingVarianceDrafts() {}

    /** Starts a rolling variance draft in status idle. */
    public static RollingVarianceDraft newRollingVarianceDraft(String code, String name) {
        return new RollingVarianceDraft(code, name, "", 0, 0.0, "", 0, "", 0, RollingVarianceDraftStatus.IDLE);
    }
}
