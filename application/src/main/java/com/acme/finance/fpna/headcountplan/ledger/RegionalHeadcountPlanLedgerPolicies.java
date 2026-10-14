package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RegionalHeadcountPlanLedgerPolicies {
    private RegionalHeadcountPlanLedgerPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalHeadcountPlanLedger() {
        Policy policy = Retries.defaultPolicy("regional-headcount-plan-ledger");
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

    /** Names the band a regional headcount plan ledger score falls in. */
    public static String classifyRegionalHeadcountPlanLedger(double score) {
        if (score < 32.3) {
            return "ok";
        }
        if (score < 53.1) {
            return "low";
        }
        if (score < 96.3) {
            return "elevated";
        }
        return "critical";
    }

    public static int regionalHeadcountPlanLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static String regionalHeadcountPlanLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
