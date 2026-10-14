package com.acme.finance.investor.capitalcall.forecast;

import java.util.HashMap;

public final class CapitalCallOverrides {
    private CapitalCallOverrides() {}

    /** Starts a capital call override in status new. */
    public static CapitalCallOverride newCapitalCallOverride(String code, String title) {
        return new CapitalCallOverride(
                code,
                title,
                "",
                "",
                "",
                false,
                0,
                new HashMap<>(),
                0,
                0.0,
                "",
                CapitalCallOverrideStatus.NEW);
    }
}
