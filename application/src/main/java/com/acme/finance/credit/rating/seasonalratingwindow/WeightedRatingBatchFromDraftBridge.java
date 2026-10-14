package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.credit.rating.draft.StrictRatingDraft;
import com.acme.finance.credit.rating.draft.StrictRatingDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedRatingBatchFromDraftBridge {
    private WeightedRatingBatchFromDraftBridge() {}

    public static Map<String, Double> summarizeStrictRatingDraftsForBatch(List<StrictRatingDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictRatingDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedRatingBatch> deriveWeightedRatingBatchesFromDraft(List<StrictRatingDraft> items) {
        List<WeightedRatingBatch> out = new ArrayList<>();
        for (StrictRatingDraft item : items) {
            WeightedRatingBatch derived = WeightedRatingBatches.newWeightedRatingBatch(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double allocateWeightedRatingBatch(WeightedRatingBatch item) {
        return StrictRatingDraftPolicies.strictRatingDraftWeight(8, true);
    }
}
