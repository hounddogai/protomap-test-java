package com.acme.finance.closeops.consolidation.bundle;

import com.acme.finance.closeops.journal.score.JournalScore;
import com.acme.finance.closeops.journal.score.JournalScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ConsolidationVarianceFromScoreBridge {
    private ConsolidationVarianceFromScoreBridge() {}

    public static Map<String, Double> summarizeJournalScoresForVariance(List<JournalScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (JournalScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ConsolidationVariance> deriveConsolidationVariancesFromScore(List<JournalScore> items) {
        List<ConsolidationVariance> out = new ArrayList<>();
        for (JournalScore item : items) {
            ConsolidationVariance derived = ConsolidationVariances.newConsolidationVariance(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveConsolidationVariance(ConsolidationVariance item) {
        return JournalScorePolicies.normalizeJournalScoreCode(item.getCode());
    }
}
