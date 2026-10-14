package com.acme.finance.closeops.accrual.claim;

import com.acme.finance.closeops.journal.milestone.JournalMilestone;
import com.acme.finance.closeops.journal.milestone.JournalPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualScoreFromMilestoneBridge {
    private AccrualScoreFromMilestoneBridge() {}

    public static Map<String, Double> summarizeJournalMilestonesForScore(List<JournalMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (JournalMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualScore> deriveAccrualScoresFromMilestone(List<JournalMilestone> items) {
        List<AccrualScore> out = new ArrayList<>();
        for (JournalMilestone item : items) {
            AccrualScore derived = AccrualScores.newAccrualScore(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchAccrualScore(AccrualScore item) {
        return JournalPreferencePolicies.journalPreferenceBucket(item.measuredValue());
    }
}
