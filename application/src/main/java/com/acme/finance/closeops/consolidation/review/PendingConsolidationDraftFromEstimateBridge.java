package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.closeops.journal.journalforecast.JournalEstimate;
import com.acme.finance.closeops.journal.journalforecast.SeasonalJournalForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingConsolidationDraftFromEstimateBridge {
    private PendingConsolidationDraftFromEstimateBridge() {}

    public static Map<String, Double> summarizeJournalEstimatesForDraft(List<JournalEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (JournalEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PendingConsolidationDraft> derivePendingConsolidationDraftsFromEstimate(List<JournalEstimate> items) {
        List<PendingConsolidationDraft> out = new ArrayList<>();
        for (JournalEstimate item : items) {
            PendingConsolidationDraft derived = PendingConsolidationDrafts.newPendingConsolidationDraft(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settlePendingConsolidationDraft(PendingConsolidationDraft item) {
        return SeasonalJournalForecastPolicies.seasonalJournalForecastBucket(item.netExposure());
    }
}
