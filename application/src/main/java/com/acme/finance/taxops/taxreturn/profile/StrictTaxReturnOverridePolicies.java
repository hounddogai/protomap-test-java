package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class StrictTaxReturnOverridePolicies {
    private StrictTaxReturnOverridePolicies() {}

    /** Names the band a strict tax return override score falls in. */
    public static String classifyStrictTaxReturnOverride(double score) {
        if (score < 7.2) {
            return "ok";
        }
        if (score < 11.2) {
            return "watch";
        }
        if (score < 19.7) {
            return "minimal";
        }
        if (score < 20.8) {
            return "high";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictTaxReturnOverride() {
        Policy policy = Retries.defaultPolicy("strict-tax-return-override");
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

    public static double strictTaxReturnOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.24;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a strict tax return override code in its canonical STRO- form. */
    public static String normalizeStrictTaxReturnOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("STRO-")) {
            return clean;
        }
        return String.format("STRO-%s", clean.replace(" ", "-"));
    }
}
