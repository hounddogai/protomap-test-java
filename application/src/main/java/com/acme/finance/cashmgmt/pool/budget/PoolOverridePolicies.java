package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PoolOverridePolicies {
    private PoolOverridePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePoolOverride() {
        Policy policy = Retries.defaultPolicy("pool-override");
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

    public static String poolOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a pool override code in its canonical PO- form. */
    public static String normalizePoolOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PO-")) {
            return clean;
        }
        return String.format("PO-%s", clean.replace(" ", "-"));
    }
}
