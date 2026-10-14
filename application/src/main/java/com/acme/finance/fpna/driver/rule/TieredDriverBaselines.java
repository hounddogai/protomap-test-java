package com.acme.finance.fpna.driver.rule;

public final class TieredDriverBaselines {
    private TieredDriverBaselines() {}

    /** Starts a tiered driver baseline in status new. */
    public static TieredDriverBaseline newTieredDriverBaseline(String code, String label) {
        return new TieredDriverBaseline(code, label, false, "", 0, 0, TieredDriverBaselineStatus.NEW);
    }
}
