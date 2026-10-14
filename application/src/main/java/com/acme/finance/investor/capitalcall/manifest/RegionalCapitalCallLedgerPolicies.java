package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RegionalCapitalCallLedgerPolicies {
    private RegionalCapitalCallLedgerPolicies() {}

    /** Names the band a regional capital call ledger score falls in. */
    public static String classifyRegionalCapitalCallLedger(double score) {
        if (score < 14.1) {
            return "critical";
        }
        if (score < 61.1) {
            return "medium";
        }
        if (score < 79.4) {
            return "ok";
        }
        if (score < 94.2) {
            return "high";
        }
        return "watch";
    }

    public static int regionalCapitalCallLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalCapitalCallLedger() {
        Policy policy = Retries.defaultPolicy("regional-capital-call-ledger");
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
}
