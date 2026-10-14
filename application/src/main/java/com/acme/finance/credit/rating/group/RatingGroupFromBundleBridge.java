package com.acme.finance.credit.rating.group;

import com.acme.finance.credit.limitbreach.breachbundle.BatchedLimitBreachBundle;
import com.acme.finance.credit.limitbreach.breachbundle.BatchedLimitBreachBundlePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingGroupFromBundleBridge {
    private RatingGroupFromBundleBridge() {}

    public static Map<String, Double> summarizeBatchedLimitBreachBundlesForGroup(List<BatchedLimitBreachBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedLimitBreachBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RatingGroup> deriveRatingGroupsFromBundle(List<BatchedLimitBreachBundle> items) {
        List<RatingGroup> out = new ArrayList<>();
        for (BatchedLimitBreachBundle item : items) {
            RatingGroup derived = RatingGroups.newRatingGroup(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchRatingGroup(RatingGroup item) {
        return BatchedLimitBreachBundlePolicies.normalizeBatchedLimitBreachBundleCode(item.getCode());
    }
}
