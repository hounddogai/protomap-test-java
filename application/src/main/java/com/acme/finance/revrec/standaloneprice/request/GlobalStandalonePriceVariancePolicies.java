package com.acme.finance.revrec.standaloneprice.request;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class GlobalStandalonePriceVariancePolicies {
    private GlobalStandalonePriceVariancePolicies() {}

    public static int globalStandalonePriceVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Puts a global standalone price variance code in its canonical GSPV- form. */
    public static String normalizeGlobalStandalonePriceVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GSPV-")) {
            return clean;
        }
        return String.format("GSPV-%s", clean.replace(" ", "-"));
    }

    public static double globalStandalonePriceVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.26;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalStandalonePriceVariance() {
        Policy policy = Retries.defaultPolicy("global-standalone-price-variance");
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
}
