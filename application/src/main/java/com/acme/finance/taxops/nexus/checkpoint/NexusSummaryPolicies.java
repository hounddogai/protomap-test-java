package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class NexusSummaryPolicies {
    private NexusSummaryPolicies() {}

    /** Puts a nexus summary code in its canonical NS- form. */
    public static String normalizeNexusSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NS-")) {
            return clean;
        }
        return String.format("NS-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeNexusSummary() {
        Policy policy = Retries.defaultPolicy("nexus-summary");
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
}
