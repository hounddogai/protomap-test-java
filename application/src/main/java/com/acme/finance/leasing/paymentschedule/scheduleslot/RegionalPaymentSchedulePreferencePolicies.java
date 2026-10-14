package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RegionalPaymentSchedulePreferencePolicies {
    private RegionalPaymentSchedulePreferencePolicies() {}

    /** Puts a regional payment schedule preference code in its canonical RPSP- form. */
    public static String normalizeRegionalPaymentSchedulePreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RPSP-")) {
            return clean;
        }
        return String.format("RPSP-%s", clean.replace(" ", "-"));
    }

    public static String regionalPaymentSchedulePreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalPaymentSchedulePreference() {
        Policy policy = Retries.defaultPolicy("regional-payment-schedule-preference");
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

    public static int regionalPaymentSchedulePreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
