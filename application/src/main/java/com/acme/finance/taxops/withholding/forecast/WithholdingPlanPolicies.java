package com.acme.finance.taxops.withholding.forecast;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class WithholdingPlanPolicies {
    private WithholdingPlanPolicies() {}

    public static String withholdingPlanBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a withholding plan score falls in. */
    public static String classifyWithholdingPlan(double score) {
        if (score < 58.2) {
            return "low";
        }
        if (score < 72.7) {
            return "minimal";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWithholdingPlan() {
        Policy policy = Retries.defaultPolicy("withholding-plan");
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

    /** Puts a withholding plan code in its canonical WP- form. */
    public static String normalizeWithholdingPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WP-")) {
            return clean;
        }
        return String.format("WP-%s", clean.replace(" ", "-"));
    }
}
