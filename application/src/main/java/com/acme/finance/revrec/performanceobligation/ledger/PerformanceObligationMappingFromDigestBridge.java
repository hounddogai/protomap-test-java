package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.revrec.billing.digest.BillingDigest;
import com.acme.finance.revrec.billing.digest.BillingSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PerformanceObligationMappingFromDigestBridge {
    private PerformanceObligationMappingFromDigestBridge() {}

    public static Map<String, Double> summarizeBillingDigestsForMapping(List<BillingDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PerformanceObligationMapping> derivePerformanceObligationMappingsFromDigest(List<BillingDigest> items) {
        List<PerformanceObligationMapping> out = new ArrayList<>();
        for (BillingDigest item : items) {
            PerformanceObligationMapping derived = PerformanceObligationMappings.newPerformanceObligationMapping(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double computePerformanceObligationMapping(PerformanceObligationMapping item) {
        return BillingSnapshotPolicies.billingSnapshotWeight(6, true);
    }
}
