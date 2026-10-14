package com.acme.finance.fpna.driver.tier;

public final class PrimaryDriverOverrides {
    private PrimaryDriverOverrides() {}

    /** Starts a primary driver override in status planned. */
    public static PrimaryDriverOverride newPrimaryDriverOverride(String code, String label) {
        return new PrimaryDriverOverride(code, label, "", 0.0, 0.0, 0.0, 0.0, 0.0, PrimaryDriverOverrideStatus.PLANNED);
    }
}
