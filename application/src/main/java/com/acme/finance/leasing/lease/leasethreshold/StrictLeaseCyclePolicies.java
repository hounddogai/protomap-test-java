package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class StrictLeaseCyclePolicies {
    private StrictLeaseCyclePolicies() {}

    /** Puts a strict lease cycle code in its canonical SLC- form. */
    public static String normalizeStrictLeaseCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLC-")) {
            return clean;
        }
        return String.format("SLC-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictLeaseCycle() {
        Policy policy = Retries.defaultPolicy("strict-lease-cycle");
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
