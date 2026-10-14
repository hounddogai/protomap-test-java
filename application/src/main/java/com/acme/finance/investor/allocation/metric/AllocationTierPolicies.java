package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AllocationTierPolicies {
    private AllocationTierPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAllocationTier() {
        Policy policy = Retries.defaultPolicy("allocation-tier");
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

    public static double allocationTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.81;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a allocation tier code in its canonical AT- form. */
    public static String normalizeAllocationTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AT-")) {
            return clean;
        }
        return String.format("AT-%s", clean.replace(" ", "-"));
    }
}
