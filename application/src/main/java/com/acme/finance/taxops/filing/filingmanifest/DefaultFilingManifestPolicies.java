package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DefaultFilingManifestPolicies {
    private DefaultFilingManifestPolicies() {}

    /** Names the band a default filing manifest score falls in. */
    public static String classifyDefaultFilingManifest(double score) {
        if (score < 36.1) {
            return "medium";
        }
        if (score < 46.6) {
            return "watch";
        }
        return "ok";
    }

    /** Puts a default filing manifest code in its canonical DFM- form. */
    public static String normalizeDefaultFilingManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DFM-")) {
            return clean;
        }
        return String.format("DFM-%s", clean.replace(" ", "-"));
    }

    public static int defaultFilingManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultFilingManifest() {
        Policy policy = Retries.defaultPolicy("default-filing-manifest");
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
}
