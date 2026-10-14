package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class StandalonePriceTargetPolicies {
    private StandalonePriceTargetPolicies() {}

    /** Puts a standalone price target code in its canonical SPT- form. */
    public static String normalizeStandalonePriceTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPT-")) {
            return clean;
        }
        return String.format("SPT-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStandalonePriceTarget() {
        Policy policy = Retries.defaultPolicy("standalone-price-target");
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

    public static String standalonePriceTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a standalone price target score falls in. */
    public static String classifyStandalonePriceTarget(double score) {
        if (score < 20.2) {
            return "high";
        }
        if (score < 46.2) {
            return "low";
        }
        if (score < 81.0) {
            return "elevated";
        }
        if (score < 85.3) {
            return "critical";
        }
        return "medium";
    }
}
