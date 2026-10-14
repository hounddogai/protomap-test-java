package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FallbackFundPreferencePolicies {
    private FallbackFundPreferencePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackFundPreference() {
        Policy policy = Retries.defaultPolicy("fallback-fund-preference");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a fallback fund preference code in its canonical FFP- form. */
    public static String normalizeFallbackFundPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FFP-")) {
            return clean;
        }
        return String.format("FFP-%s", clean.replace(" ", "-"));
    }

    public static String fallbackFundPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int fallbackFundPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
