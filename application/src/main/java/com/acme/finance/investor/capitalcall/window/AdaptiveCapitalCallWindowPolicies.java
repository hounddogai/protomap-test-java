package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AdaptiveCapitalCallWindowPolicies {
    private AdaptiveCapitalCallWindowPolicies() {}

    /** Puts a adaptive capital call window code in its canonical ACCW- form. */
    public static String normalizeAdaptiveCapitalCallWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACCW-")) {
            return clean;
        }
        return String.format("ACCW-%s", clean.replace(" ", "-"));
    }

    public static String adaptiveCapitalCallWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveCapitalCallWindow() {
        Policy policy = Retries.defaultPolicy("adaptive-capital-call-window");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a adaptive capital call window score falls in. */
    public static String classifyAdaptiveCapitalCallWindow(double score) {
        if (score < 30.5) {
            return "watch";
        }
        if (score < 70.6) {
            return "elevated";
        }
        if (score < 96.8) {
            return "minimal";
        }
        if (score < 99.7) {
            return "critical";
        }
        return "high";
    }
}
