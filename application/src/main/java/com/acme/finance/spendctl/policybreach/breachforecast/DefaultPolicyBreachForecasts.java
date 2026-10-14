package com.acme.finance.spendctl.policybreach.breachforecast;

public final class DefaultPolicyBreachForecasts {
    private DefaultPolicyBreachForecasts() {}

    /** Starts a default policy breach forecast in status draft. */
    public static DefaultPolicyBreachForecast newDefaultPolicyBreachForecast(String code, String name) {
        return new DefaultPolicyBreachForecast(code, name, "", 0.0, 0, DefaultPolicyBreachForecastStatus.DRAFT);
    }
}
