package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DistributionProfilePolicies {
    private DistributionProfilePolicies() {}

    /** Puts a distribution profile code in its canonical DP- form. */
    public static String normalizeDistributionProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DP-")) {
            return clean;
        }
        return String.format("DP-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDistributionProfile() {
        Policy policy = Retries.defaultPolicy("distribution-profile");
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
}
