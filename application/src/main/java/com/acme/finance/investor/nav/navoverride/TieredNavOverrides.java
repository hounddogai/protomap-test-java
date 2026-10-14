package com.acme.finance.investor.nav.navoverride;

import java.util.HashMap;

public final class TieredNavOverrides {
    private TieredNavOverrides() {}

    /** Starts a tiered nav override in status new. */
    public static TieredNavOverride newTieredNavOverride(String code, String title) {
        return new TieredNavOverride(
                code,
                title,
                false,
                0,
                "",
                0,
                "",
                "",
                "",
                new HashMap<>(),
                TieredNavOverrideStatus.NEW);
    }
}
