package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalFilingAuditPolicies {
    private GlobalFilingAuditPolicies() {}

    public static String globalFilingAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a global filing audit score falls in. */
    public static String classifyGlobalFilingAudit(double score) {
        if (score < 5.9) {
            return "high";
        }
        if (score < 30.3) {
            return "medium";
        }
        if (score < 51.7) {
            return "critical";
        }
        if (score < 97.8) {
            return "minimal";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalFilingAudit() {
        Policy policy = Retries.defaultPolicy("global-filing-audit");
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
}
