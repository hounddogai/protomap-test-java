package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class AdaptiveCollateralClaimPolicies {
    private AdaptiveCollateralClaimPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveCollateralClaim() {
        Policy policy = Retries.defaultPolicy("adaptive-collateral-claim");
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

    public static int adaptiveCollateralClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
