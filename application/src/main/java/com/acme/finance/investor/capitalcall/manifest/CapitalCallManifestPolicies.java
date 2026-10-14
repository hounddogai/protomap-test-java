package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CapitalCallManifestPolicies {
    private CapitalCallManifestPolicies() {}

    /** Names the band a capital call manifest score falls in. */
    public static String classifyCapitalCallManifest(double score) {
        if (score < 6.5) {
            return "watch";
        }
        if (score < 8.3) {
            return "elevated";
        }
        if (score < 32.7) {
            return "minimal";
        }
        if (score < 74.7) {
            return "medium";
        }
        return "low";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCapitalCallManifest() {
        Policy policy = Retries.defaultPolicy("capital-call-manifest");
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

    public static int capitalCallManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a capital call manifest code in its canonical CCM- form. */
    public static String normalizeCapitalCallManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CCM-")) {
            return clean;
        }
        return String.format("CCM-%s", clean.replace(" ", "-"));
    }
}
