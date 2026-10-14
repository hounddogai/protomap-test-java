package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ExposureSnapshotPolicies {
    private ExposureSnapshotPolicies() {}

    /** Puts a exposure snapshot code in its canonical ES- form. */
    public static String normalizeExposureSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ES-")) {
            return clean;
        }
        return String.format("ES-%s", clean.replace(" ", "-"));
    }

    /** Names the band a exposure snapshot score falls in. */
    public static String classifyExposureSnapshot(double score) {
        if (score < 14.5) {
            return "watch";
        }
        if (score < 46.7) {
            return "elevated";
        }
        if (score < 61.9) {
            return "critical";
        }
        if (score < 98.1) {
            return "low";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeExposureSnapshot() {
        Policy policy = Retries.defaultPolicy("exposure-snapshot");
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
