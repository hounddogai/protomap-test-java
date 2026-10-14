package com.acme.finance.revrec.billing.billingsnapshot;

import com.acme.finance.revrec.performanceobligation.primaryobligationsegment.TieredPerformanceObligationSegment;
import com.acme.finance.revrec.performanceobligation.primaryobligationsegment.TieredPerformanceObligationSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyBillingSnapshotFromSegmentBridge {
    private LegacyBillingSnapshotFromSegmentBridge() {}

    public static Map<String, Double> summarizeTieredPerformanceObligationSegmentsForSnapshot(List<TieredPerformanceObligationSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredPerformanceObligationSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyBillingSnapshot> deriveLegacyBillingSnapshotsFromSegment(List<TieredPerformanceObligationSegment> items) {
        List<LegacyBillingSnapshot> out = new ArrayList<>();
        for (TieredPerformanceObligationSegment item : items) {
            LegacyBillingSnapshot derived = LegacyBillingSnapshots.newLegacyBillingSnapshot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitLegacyBillingSnapshot(LegacyBillingSnapshot item) {
        return TieredPerformanceObligationSegmentPolicies.normalizeTieredPerformanceObligationSegmentCode(
                item.getCode());
    }
}
