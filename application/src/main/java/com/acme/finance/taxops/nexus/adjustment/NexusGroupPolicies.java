package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class NexusGroupPolicies {
    private NexusGroupPolicies() {}

    /** Names the band a nexus group score falls in. */
    public static String classifyNexusGroup(double score) {
        if (score < 5.6) {
            return "watch";
        }
        if (score < 75.1) {
            return "high";
        }
        return "medium";
    }

    /** Puts a nexus group code in its canonical NG- form. */
    public static String normalizeNexusGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NG-")) {
            return clean;
        }
        return String.format("NG-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeNexusGroup() {
        Policy policy = Retries.defaultPolicy("nexus-group");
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
