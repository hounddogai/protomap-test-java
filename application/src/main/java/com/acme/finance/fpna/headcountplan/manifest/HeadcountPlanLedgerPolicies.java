package com.acme.finance.fpna.headcountplan.manifest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class HeadcountPlanLedgerPolicies {
    private HeadcountPlanLedgerPolicies() {}

    /** Counts how many amounts fit in a budget of 28105.0, in order. */
    public static int headcountPlanLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 28105.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeHeadcountPlanLedger() {
        Policy policy = Retries.defaultPolicy("headcount-plan-ledger");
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

    /** Names the band a headcount plan ledger score falls in. */
    public static String classifyHeadcountPlanLedger(double score) {
        if (score < 3.6) {
            return "low";
        }
        if (score < 22.2) {
            return "high";
        }
        if (score < 71.7) {
            return "watch";
        }
        if (score < 96.8) {
            return "medium";
        }
        return "ok";
    }

    public static int headcountPlanLedgerSpan(int start, int end) {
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
