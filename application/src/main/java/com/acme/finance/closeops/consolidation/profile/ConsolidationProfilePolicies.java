package com.acme.finance.closeops.consolidation.profile;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ConsolidationProfilePolicies {
    private ConsolidationProfilePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeConsolidationProfile() {
        Policy policy = Retries.defaultPolicy("consolidation-profile");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int consolidationProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a consolidation profile code in its canonical CP- form. */
    public static String normalizeConsolidationProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CP-")) {
            return clean;
        }
        return String.format("CP-%s", clean.replace(" ", "-"));
    }

    public static String consolidationProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
