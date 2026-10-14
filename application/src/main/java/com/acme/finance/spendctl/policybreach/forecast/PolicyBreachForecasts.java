package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;

public final class PolicyBreachForecasts {
    private PolicyBreachForecasts() {}

    /** Starts a policy breach forecast in status new. */
    public static PolicyBreachForecast newPolicyBreachForecast(String code, String name) {
        return new PolicyBreachForecast(
                code,
                name,
                0.0,
                "",
                new ArrayList<>(),
                "",
                "",
                false,
                "",
                0,
                0,
                PolicyBreachForecastStatus.NEW);
    }
}
