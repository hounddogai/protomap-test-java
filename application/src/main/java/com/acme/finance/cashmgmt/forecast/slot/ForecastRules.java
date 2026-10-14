package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;

public final class ForecastRules {
    private ForecastRules() {}

    /** Starts a forecast rule in status idle. */
    public static ForecastRule newForecastRule(String code, String title) {
        return new ForecastRule(code, title, "", 0.0, "", new ArrayList<>(), "", ForecastRuleStatus.IDLE);
    }
}
