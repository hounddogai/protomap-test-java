package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PendingNexusMappingPolicies {
    private PendingNexusMappingPolicies() {}

    public static int pendingNexusMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingNexusMapping() {
        Policy policy = Retries.defaultPolicy("pending-nexus-mapping");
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

    /** Puts a pending nexus mapping code in its canonical PNM- form. */
    public static String normalizePendingNexusMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PNM-")) {
            return clean;
        }
        return String.format("PNM-%s", clean.replace(" ", "-"));
    }
}
