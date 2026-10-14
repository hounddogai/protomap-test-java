package com.acme.finance.leasing.remeasurement.claim;

public final class LegacyRemeasurementClaims {
    private LegacyRemeasurementClaims() {}

    /** Starts a legacy remeasurement claim in status planned. */
    public static LegacyRemeasurementClaim newLegacyRemeasurementClaim(String code, String label) {
        return new LegacyRemeasurementClaim(code, label, false, "", "", 0, "", LegacyRemeasurementClaimStatus.PLANNED);
    }
}
