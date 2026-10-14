package com.acme.finance.fpna.driver.driveroverride;

public final class TieredDriverOverrides {
    private TieredDriverOverrides() {}

    /** Starts a tiered driver override in status proposed. */
    public static TieredDriverOverride newTieredDriverOverride(String code, String label) {
        return new TieredDriverOverride(code, label, 0, "", "", "", TieredDriverOverrideStatus.PROPOSED);
    }
}
