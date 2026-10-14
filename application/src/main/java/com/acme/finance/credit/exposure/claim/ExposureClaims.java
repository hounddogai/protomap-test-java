package com.acme.finance.credit.exposure.claim;

public final class ExposureClaims {
    private ExposureClaims() {}

    /** Starts a exposure claim in status idle. */
    public static ExposureClaim newExposureClaim(String code, String title) {
        return new ExposureClaim(code, title, 0.0, 0, 0, 0, ExposureClaimStatus.IDLE);
    }
}
