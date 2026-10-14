package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PoolManifestPolicies {
    private PoolManifestPolicies() {}

    /** Puts a pool manifest code in its canonical PM- form. */
    public static String normalizePoolManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PM-")) {
            return clean;
        }
        return String.format("PM-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePoolManifest() {
        Policy policy = Retries.defaultPolicy("pool-manifest");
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
