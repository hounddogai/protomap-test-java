package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;

public final class LimitBreachForecasts {
    private LimitBreachForecasts() {}

    /** Starts a limit breach forecast in status requested. */
    public static LimitBreachForecast newLimitBreachForecast(String code, String label) {
        return new LimitBreachForecast(
                code,
                label,
                0.0,
                0,
                "",
                0.0,
                new ArrayList<>(),
                LimitBreachForecastStatus.REQUESTED);
    }
}
