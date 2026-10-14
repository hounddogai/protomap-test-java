package com.acme.finance.credit.collateral.agreement;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RegionalCollateralAgreementPolicies {
    private RegionalCollateralAgreementPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalCollateralAgreement() {
        Policy policy = Retries.defaultPolicy("regional-collateral-agreement");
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

    public static double regionalCollateralAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.79;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
