package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ScenarioMilestonePolicies {
    private ScenarioMilestonePolicies() {}

    /** Puts a scenario milestone code in its canonical SM- form. */
    public static String normalizeScenarioMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SM-")) {
            return clean;
        }
        return String.format("SM-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScenarioMilestone() {
        Policy policy = Retries.defaultPolicy("scenario-milestone");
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
}
