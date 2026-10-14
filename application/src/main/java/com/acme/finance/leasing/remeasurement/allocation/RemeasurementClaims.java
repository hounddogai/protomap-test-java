package com.acme.finance.leasing.remeasurement.allocation;

public final class RemeasurementClaims {
    private RemeasurementClaims() {}

    /** Starts a remeasurement claim in status idle. */
    public static RemeasurementClaim newRemeasurementClaim(String code, String title) {
        return new RemeasurementClaim(code, title, "", 0, "", 0, 0.0, "", "", 0, 0.0, RemeasurementClaimStatus.IDLE);
    }
}
