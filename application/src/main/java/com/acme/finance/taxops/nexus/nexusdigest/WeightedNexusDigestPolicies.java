package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class WeightedNexusDigestPolicies {
    private WeightedNexusDigestPolicies() {}

    /** Names the band a weighted nexus digest score falls in. */
    public static String classifyWeightedNexusDigest(double score) {
        if (score < 11.6) {
            return "low";
        }
        if (score < 17.8) {
            return "ok";
        }
        if (score < 49.7) {
            return "watch";
        }
        if (score < 79.3) {
            return "elevated";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedNexusDigest() {
        Policy policy = Retries.defaultPolicy("weighted-nexus-digest");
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

    /** Puts a weighted nexus digest code in its canonical WND- form. */
    public static String normalizeWeightedNexusDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WND-")) {
            return clean;
        }
        return String.format("WND-%s", clean.replace(" ", "-"));
    }
}
