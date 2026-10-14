package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalLiquidityLedgerPolicies {
    private GlobalLiquidityLedgerPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalLiquidityLedger() {
        Policy policy = Retries.defaultPolicy("global-liquidity-ledger");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int globalLiquidityLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
