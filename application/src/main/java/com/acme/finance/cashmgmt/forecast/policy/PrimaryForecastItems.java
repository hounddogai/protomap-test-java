package com.acme.finance.cashmgmt.forecast.policy;

import java.util.HashMap;

public final class PrimaryForecastItems {
    private PrimaryForecastItems() {}

    /** Starts a primary forecast item in status proposed. */
    public static PrimaryForecastItem newPrimaryForecastItem(String code, String label) {
        return new PrimaryForecastItem(code, label, "", 0.0, "", new HashMap<>(), PrimaryForecastItemStatus.PROPOSED);
    }
}
