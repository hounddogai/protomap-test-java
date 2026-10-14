package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ScheduledScheduleAssignmentPolicies {
    private ScheduledScheduleAssignmentPolicies() {}

    /** Counts how many amounts fit in a budget of 83775.0, in order. */
    public static int scheduledScheduleAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 83775.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledScheduleAssignment() {
        Policy policy = Retries.defaultPolicy("scheduled-schedule-assignment");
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

    /** Puts a scheduled schedule assignment code in its canonical SSA- form. */
    public static String normalizeScheduledScheduleAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSA-")) {
            return clean;
        }
        return String.format("SSA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a scheduled schedule assignment score falls in. */
    public static String classifyScheduledScheduleAssignment(double score) {
        if (score < 9.2) {
            return "critical";
        }
        if (score < 25.6) {
            return "minimal";
        }
        if (score < 48.7) {
            return "watch";
        }
        if (score < 93.9) {
            return "ok";
        }
        return "elevated";
    }
}
