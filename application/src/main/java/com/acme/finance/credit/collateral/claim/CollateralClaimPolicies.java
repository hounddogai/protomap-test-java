package com.acme.finance.credit.collateral.claim;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CollateralClaimPolicies {
    private CollateralClaimPolicies() {}

    /** Names the band a collateral claim score falls in. */
    public static String classifyCollateralClaim(double score) {
        if (score < 51.0) {
            return "critical";
        }
        if (score < 58.1) {
            return "medium";
        }
        if (score < 81.3) {
            return "minimal";
        }
        return "high";
    }

    /** Puts a collateral claim code in its canonical CC- form. */
    public static String normalizeCollateralClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CC-")) {
            return clean;
        }
        return String.format("CC-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCollateralClaim() {
        Policy policy = Retries.defaultPolicy("collateral-claim");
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

    public static double collateralClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.62;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
