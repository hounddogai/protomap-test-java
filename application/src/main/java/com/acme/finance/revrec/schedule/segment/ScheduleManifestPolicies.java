package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ScheduleManifestPolicies {
    private ScheduleManifestPolicies() {}

    /** Names the band a schedule manifest score falls in. */
    public static String classifyScheduleManifest(double score) {
        if (score < 20.7) {
            return "ok";
        }
        if (score < 29.8) {
            return "watch";
        }
        if (score < 66.6) {
            return "high";
        }
        return "minimal";
    }

    /** Puts a schedule manifest code in its canonical SM- form. */
    public static String normalizeScheduleManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SM-")) {
            return clean;
        }
        return String.format("SM-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 79187.0, in order. */
    public static int scheduleManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79187.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduleManifest() {
        Policy policy = Retries.defaultPolicy("schedule-manifest");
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
