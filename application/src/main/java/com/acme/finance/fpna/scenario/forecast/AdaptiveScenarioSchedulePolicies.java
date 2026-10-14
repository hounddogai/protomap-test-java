package com.acme.finance.fpna.scenario.forecast;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AdaptiveScenarioSchedulePolicies {
    private AdaptiveScenarioSchedulePolicies() {}

    /** Puts a adaptive scenario schedule code in its canonical ASS- form. */
    public static String normalizeAdaptiveScenarioScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ASS-")) {
            return clean;
        }
        return String.format("ASS-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveScenarioSchedule() {
        Policy policy = Retries.defaultPolicy("adaptive-scenario-schedule");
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

    /** Names the band a adaptive scenario schedule score falls in. */
    public static String classifyAdaptiveScenarioSchedule(double score) {
        if (score < 2.1) {
            return "ok";
        }
        if (score < 14.7) {
            return "watch";
        }
        if (score < 90.3) {
            return "low";
        }
        return "medium";
    }

    public static String adaptiveScenarioScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
