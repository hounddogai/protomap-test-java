package com.acme.finance.closeops.periodclose.score;

import com.acme.finance.closeops.journal.journalpreference.StrictJournalPreference;
import com.acme.finance.closeops.journal.journalpreference.StrictJournalPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptivePeriodCloseScoreFromPreferenceBridge {
    private AdaptivePeriodCloseScoreFromPreferenceBridge() {}

    public static Map<String, Double> summarizeStrictJournalPreferencesForScore(List<StrictJournalPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictJournalPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptivePeriodCloseScore> deriveAdaptivePeriodCloseScoresFromPreference(List<StrictJournalPreference> items) {
        List<AdaptivePeriodCloseScore> out = new ArrayList<>();
        for (StrictJournalPreference item : items) {
            AdaptivePeriodCloseScore derived = AdaptivePeriodCloseScores.newAdaptivePeriodCloseScore(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateAdaptivePeriodCloseScore(AdaptivePeriodCloseScore item) {
        return StrictJournalPreferencePolicies.normalizeStrictJournalPreferenceCode(item.getCode());
    }
}
