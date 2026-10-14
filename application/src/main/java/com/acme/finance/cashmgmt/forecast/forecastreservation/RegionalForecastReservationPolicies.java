package com.acme.finance.cashmgmt.forecast.forecastreservation;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RegionalForecastReservationPolicies {
    private RegionalForecastReservationPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalForecastReservation() {
        Policy policy = Retries.defaultPolicy("regional-forecast-reservation");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int regionalForecastReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static String regionalForecastReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
