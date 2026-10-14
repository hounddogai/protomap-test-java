package com.acme.finance.fpna.driver.proposal;

public final class TieredDriverWindows {
    private TieredDriverWindows() {}

    /** Starts a tiered driver window in status new. */
    public static TieredDriverWindow newTieredDriverWindow(String code, String name) {
        return new TieredDriverWindow(code, name, "", 0, 0.0, 0.0, 0, 0.0, "", "", 0, TieredDriverWindowStatus.NEW);
    }
}
