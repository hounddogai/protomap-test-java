package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class SeasonalJournalSchedulePolicies {
    private SeasonalJournalSchedulePolicies() {}

    /** Names the band a seasonal journal schedule score falls in. */
    public static String classifySeasonalJournalSchedule(double score) {
        if (score < 36.2) {
            return "critical";
        }
        if (score < 66.7) {
            return "ok";
        }
        if (score < 78.3) {
            return "watch";
        }
        if (score < 80.8) {
            return "low";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalJournalSchedule() {
        Policy policy = Retries.defaultPolicy("seasonal-journal-schedule");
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
