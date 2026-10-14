package com.acme.finance.fpna.scenario.scenarioaudit;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RegionalScenarioAuditPolicies {
    private RegionalScenarioAuditPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalScenarioAudit() {
        Policy policy = Retries.defaultPolicy("regional-scenario-audit");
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

    public static int regionalScenarioAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
