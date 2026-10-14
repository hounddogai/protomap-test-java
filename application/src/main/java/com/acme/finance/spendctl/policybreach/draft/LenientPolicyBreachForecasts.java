package com.acme.finance.spendctl.policybreach.draft;

public final class LenientPolicyBreachForecasts {
    private LenientPolicyBreachForecasts() {}

    /** Starts a lenient policy breach forecast in status open. */
    public static LenientPolicyBreachForecast newLenientPolicyBreachForecast(String code, String label) {
        return new LenientPolicyBreachForecast(
                code,
                label,
                0,
                0,
                "",
                0.0,
                0.0,
                "",
                0.0,
                "",
                LenientPolicyBreachForecastStatus.OPEN);
    }
}
