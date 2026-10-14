package com.acme.finance.cashmgmt.forecast.forecastaudit;

public final class AdaptiveForecastRules {
    private AdaptiveForecastRules() {}

    /** Starts a adaptive forecast rule in status created. */
    public static AdaptiveForecastRule newAdaptiveForecastRule(String code, String name) {
        return new AdaptiveForecastRule(code, name, "", 0.0, "", 0.0, 0.0, "", 0.0, AdaptiveForecastRuleStatus.CREATED);
    }
}
