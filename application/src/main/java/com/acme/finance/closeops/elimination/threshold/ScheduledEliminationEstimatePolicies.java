package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ScheduledEliminationEstimatePolicies {
    private ScheduledEliminationEstimatePolicies() {}

    public static String scheduledEliminationEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledEliminationEstimate() {
        Policy policy = Retries.defaultPolicy("scheduled-elimination-estimate");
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

    /** Puts a scheduled elimination estimate code in its canonical SEE- form. */
    public static String normalizeScheduledEliminationEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SEE-")) {
            return clean;
        }
        return String.format("SEE-%s", clean.replace(" ", "-"));
    }

    /** Names the band a scheduled elimination estimate score falls in. */
    public static String classifyScheduledEliminationEstimate(double score) {
        if (score < 38.5) {
            return "high";
        }
        if (score < 53.0) {
            return "medium";
        }
        return "critical";
    }
}
