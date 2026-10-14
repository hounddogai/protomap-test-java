package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AllocationPlanPolicies {
    private AllocationPlanPolicies() {}

    /** Puts a allocation plan code in its canonical AP- form. */
    public static String normalizeAllocationPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AP-")) {
            return clean;
        }
        return String.format("AP-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAllocationPlan() {
        Policy policy = Retries.defaultPolicy("allocation-plan");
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
}
