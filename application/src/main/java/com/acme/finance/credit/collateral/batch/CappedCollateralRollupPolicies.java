package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CappedCollateralRollupPolicies {
    private CappedCollateralRollupPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedCollateralRollup() {
        Policy policy = Retries.defaultPolicy("capped-collateral-rollup");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a capped collateral rollup code in its canonical CCR- form. */
    public static String normalizeCappedCollateralRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CCR-")) {
            return clean;
        }
        return String.format("CCR-%s", clean.replace(" ", "-"));
    }
}
