package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.credit.rating.target.RatingDraft;
import com.acme.finance.credit.rating.target.RatingRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryLimitBreachCheckpointFromDraftBridge {
    private PrimaryLimitBreachCheckpointFromDraftBridge() {}

    public static Map<String, Double> summarizeRatingDraftsForCheckpoint(List<RatingDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RatingDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryLimitBreachCheckpoint> derivePrimaryLimitBreachCheckpointsFromDraft(List<RatingDraft> items) {
        List<PrimaryLimitBreachCheckpoint> out = new ArrayList<>();
        for (RatingDraft item : items) {
            PrimaryLimitBreachCheckpoint derived = PrimaryLimitBreachCheckpoints.newPrimaryLimitBreachCheckpoint(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double rankPrimaryLimitBreachCheckpoint(PrimaryLimitBreachCheckpoint item) {
        return RatingRecordPolicies.ratingRecordWeight(4, true);
    }
}
