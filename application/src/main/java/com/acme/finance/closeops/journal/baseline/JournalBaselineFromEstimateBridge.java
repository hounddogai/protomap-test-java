package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.closeops.periodclose.closeestimate.SeasonalPeriodCloseBatchPolicies;
import com.acme.finance.closeops.periodclose.closeestimate.WeightedPeriodCloseEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class JournalBaselineFromEstimateBridge {
    private JournalBaselineFromEstimateBridge() {}

    public static Map<String, Double> summarizeWeightedPeriodCloseEstimatesForBaseline(List<WeightedPeriodCloseEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedPeriodCloseEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<JournalBaseline> deriveJournalBaselinesFromEstimate(List<WeightedPeriodCloseEstimate> items) {
        List<JournalBaseline> out = new ArrayList<>();
        for (WeightedPeriodCloseEstimate item : items) {
            JournalBaseline derived = JournalBaselines.newJournalBaseline(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankJournalBaseline(JournalBaseline item) {
        return SeasonalPeriodCloseBatchPolicies.classifySeasonalPeriodCloseBatch(item.effectiveValue());
    }
}
