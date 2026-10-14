package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.closeops.consolidation.review.TieredConsolidationException;
import com.acme.finance.closeops.consolidation.review.TieredConsolidationExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictJournalPreferenceFromExceptionBridge {
    private StrictJournalPreferenceFromExceptionBridge() {}

    public static Map<String, Double> summarizeTieredConsolidationExceptionsForPreference(List<TieredConsolidationException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredConsolidationException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<StrictJournalPreference> deriveStrictJournalPreferencesFromException(List<TieredConsolidationException> items) {
        List<StrictJournalPreference> out = new ArrayList<>();
        for (TieredConsolidationException item : items) {
            StrictJournalPreference derived = StrictJournalPreferences.newStrictJournalPreference(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double splitStrictJournalPreference(StrictJournalPreference item) {
        return TieredConsolidationExceptionPolicies.tieredConsolidationExceptionWeight(4, true);
    }
}
