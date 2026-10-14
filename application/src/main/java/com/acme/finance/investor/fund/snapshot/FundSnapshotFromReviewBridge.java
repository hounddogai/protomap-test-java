package com.acme.finance.investor.fund.snapshot;

import com.acme.finance.investor.distribution.policy.RegionalDistributionForecastPolicies;
import com.acme.finance.investor.distribution.policy.ScheduledDistributionReview;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundSnapshotFromReviewBridge {
    private FundSnapshotFromReviewBridge() {}

    public static Map<String, Double> summarizeScheduledDistributionReviewsForSnapshot(List<ScheduledDistributionReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledDistributionReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FundSnapshot> deriveFundSnapshotsFromReview(List<ScheduledDistributionReview> items) {
        List<FundSnapshot> out = new ArrayList<>();
        for (ScheduledDistributionReview item : items) {
            FundSnapshot derived = FundSnapshots.newFundSnapshot(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleFundSnapshot(FundSnapshot item) {
        return RegionalDistributionForecastPolicies.regionalDistributionForecastWeight(3, true);
    }
}
