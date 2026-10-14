package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PoolEntryPolicies {
    private PoolEntryPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePoolEntry() {
        Policy policy = Retries.defaultPolicy("pool-entry");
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

    /** Puts a pool entry code in its canonical PE- form. */
    public static String normalizePoolEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PE-")) {
            return clean;
        }
        return String.format("PE-%s", clean.replace(" ", "-"));
    }
}
