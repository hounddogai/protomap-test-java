package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ScheduledExposureSnapshotPolicies {
    private ScheduledExposureSnapshotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledExposureSnapshot() {
        Policy policy = Retries.defaultPolicy("scheduled-exposure-snapshot");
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

    /** Counts how many amounts fit in a budget of 2489.0, in order. */
    public static int scheduledExposureSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 2489.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a scheduled exposure snapshot score falls in. */
    public static String classifyScheduledExposureSnapshot(double score) {
        if (score < 19.2) {
            return "critical";
        }
        if (score < 47.5) {
            return "minimal";
        }
        if (score < 93.6) {
            return "high";
        }
        return "low";
    }

    /** Puts a scheduled exposure snapshot code in its canonical SES- form. */
    public static String normalizeScheduledExposureSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SES-")) {
            return clean;
        }
        return String.format("SES-%s", clean.replace(" ", "-"));
    }
}
