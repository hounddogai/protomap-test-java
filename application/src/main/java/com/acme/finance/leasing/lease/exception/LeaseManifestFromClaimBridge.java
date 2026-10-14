package com.acme.finance.leasing.lease.exception;

import com.acme.finance.leasing.remeasurement.allocation.RemeasurementClaim;
import com.acme.finance.leasing.remeasurement.allocation.RemeasurementPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LeaseManifestFromClaimBridge {
    private LeaseManifestFromClaimBridge() {}

    public static Map<String, Double> summarizeRemeasurementClaimsForManifest(List<RemeasurementClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<LeaseManifest> deriveLeaseManifestsFromClaim(List<RemeasurementClaim> items) {
        List<LeaseManifest> out = new ArrayList<>();
        for (RemeasurementClaim item : items) {
            LeaseManifest derived = LeaseManifests.newLeaseManifest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double splitLeaseManifest(LeaseManifest item) {
        return RemeasurementPlanPolicies.remeasurementPlanWeight(3, true);
    }
}
