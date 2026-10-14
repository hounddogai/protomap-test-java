package com.acme.finance.fpna.driver.agreement;

public final class DriverClaims {
    private DriverClaims() {}

    /** Starts a driver claim in status planned. */
    public static DriverClaim newDriverClaim(String code, String title) {
        return new DriverClaim(code, title, "", 0.0, 0, 0, DriverClaimStatus.PLANNED);
    }
}
