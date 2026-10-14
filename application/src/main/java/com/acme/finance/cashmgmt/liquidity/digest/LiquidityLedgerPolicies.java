package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LiquidityLedgerPolicies {
    private LiquidityLedgerPolicies() {}

    public static int liquidityLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLiquidityLedger() {
        Policy policy = Retries.defaultPolicy("liquidity-ledger");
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
