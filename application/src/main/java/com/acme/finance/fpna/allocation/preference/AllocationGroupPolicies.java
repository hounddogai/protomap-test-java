package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AllocationGroupPolicies {
    private AllocationGroupPolicies() {}

    /** Puts a allocation group code in its canonical AG- form. */
    public static String normalizeAllocationGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AG-")) {
            return clean;
        }
        return String.format("AG-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAllocationGroup() {
        Policy policy = Retries.defaultPolicy("allocation-group");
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
}
