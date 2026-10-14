package com.acme.finance.credit.rating.group;

import com.acme.finance.credit.creditline.milestone.CreditLineSnapshot;
import com.acme.finance.credit.creditline.milestone.CreditLineSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingGroupFromSnapshotBridge {
    private RatingGroupFromSnapshotBridge() {}

    public static Map<String, Double> summarizeCreditLineSnapshotsForGroup(List<CreditLineSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RatingGroup> deriveRatingGroupsFromSnapshot(List<CreditLineSnapshot> items) {
        List<RatingGroup> out = new ArrayList<>();
        for (CreditLineSnapshot item : items) {
            RatingGroup derived = RatingGroups.newRatingGroup(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleRatingGroup(RatingGroup item) {
        return CreditLineSnapshotPolicies.creditLineSnapshotBucket(item.adjustedLoad());
    }
}
