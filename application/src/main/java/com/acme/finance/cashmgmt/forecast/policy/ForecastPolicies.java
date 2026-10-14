package com.acme.finance.cashmgmt.forecast.policy;

public final class ForecastPolicies {
    private ForecastPolicies() {}

    /** Starts a forecast policy in status idle. */
    public static ForecastPolicy newForecastPolicy(String code, String title) {
        return new ForecastPolicy(code, title, "", 0.0, 0, 0.0, "", ForecastPolicyStatus.IDLE);
    }
}
