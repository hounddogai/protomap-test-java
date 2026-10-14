package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ManualLimitBreachSnapshotPolicies {
    private ManualLimitBreachSnapshotPolicies() {}

    /** Names the band a manual limit breach snapshot score falls in. */
    public static String classifyManualLimitBreachSnapshot(double score) {
        if (score < 89.9) {
            return "high";
        }
        if (score < 90.6) {
            return "medium";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualLimitBreachSnapshot() {
        Policy policy = Retries.defaultPolicy("manual-limit-breach-snapshot");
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

    /** Puts a manual limit breach snapshot code in its canonical MLBS- form. */
    public static String normalizeManualLimitBreachSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MLBS-")) {
            return clean;
        }
        return String.format("MLBS-%s", clean.replace(" ", "-"));
    }
}
