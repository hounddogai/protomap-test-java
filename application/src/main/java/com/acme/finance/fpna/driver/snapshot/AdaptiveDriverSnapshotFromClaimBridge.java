package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.fpna.variance.variancegroup.PrimaryVarianceGroupPolicies;
import com.acme.finance.fpna.variance.variancegroup.VarianceClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveDriverSnapshotFromClaimBridge {
    private AdaptiveDriverSnapshotFromClaimBridge() {}

    public static Map<String, Double> summarizeVarianceClaimsForSnapshot(List<VarianceClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VarianceClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveDriverSnapshot> deriveAdaptiveDriverSnapshotsFromClaim(List<VarianceClaim> items) {
        List<AdaptiveDriverSnapshot> out = new ArrayList<>();
        for (VarianceClaim item : items) {
            AdaptiveDriverSnapshot derived = AdaptiveDriverSnapshots.newAdaptiveDriverSnapshot(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchAdaptiveDriverSnapshot(AdaptiveDriverSnapshot item) {
        return PrimaryVarianceGroupPolicies.primaryVarianceGroupBucket(item.adjustedValue());
    }
}
