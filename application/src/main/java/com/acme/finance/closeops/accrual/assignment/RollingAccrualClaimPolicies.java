package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RollingAccrualClaimPolicies {
    private RollingAccrualClaimPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingAccrualClaim() {
        Policy policy = Retries.defaultPolicy("rolling-accrual-claim");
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

    /** Puts a rolling accrual claim code in its canonical RAC- form. */
    public static String normalizeRollingAccrualClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RAC-")) {
            return clean;
        }
        return String.format("RAC-%s", clean.replace(" ", "-"));
    }

    /** Names the band a rolling accrual claim score falls in. */
    public static String classifyRollingAccrualClaim(double score) {
        if (score < 2.8) {
            return "minimal";
        }
        if (score < 50.9) {
            return "medium";
        }
        if (score < 72.4) {
            return "high";
        }
        return "ok";
    }
}
