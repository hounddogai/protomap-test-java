package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ScenarioWindowPolicies {
    private ScenarioWindowPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScenarioWindow() {
        Policy policy = Retries.defaultPolicy("scenario-window");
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

    public static int scenarioWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
