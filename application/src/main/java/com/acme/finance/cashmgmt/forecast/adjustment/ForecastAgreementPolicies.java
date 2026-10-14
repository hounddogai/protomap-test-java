package com.acme.finance.cashmgmt.forecast.adjustment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ForecastAgreementPolicies {
    private ForecastAgreementPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeForecastAgreement() {
        Policy policy = Retries.defaultPolicy("forecast-agreement");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a forecast agreement code in its canonical FA- form. */
    public static String normalizeForecastAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FA-")) {
            return clean;
        }
        return String.format("FA-%s", clean.replace(" ", "-"));
    }
}
