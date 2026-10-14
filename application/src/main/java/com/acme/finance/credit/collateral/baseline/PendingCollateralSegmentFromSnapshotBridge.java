package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.credit.covenant.plan.CovenantSnapshot;
import com.acme.finance.credit.covenant.plan.StrictCovenantPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingCollateralSegmentFromSnapshotBridge {
    private PendingCollateralSegmentFromSnapshotBridge() {}

    public static Map<String, Double> summarizeCovenantSnapshotsForSegment(List<CovenantSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PendingCollateralSegment> derivePendingCollateralSegmentsFromSnapshot(List<CovenantSnapshot> items) {
        List<PendingCollateralSegment> out = new ArrayList<>();
        for (CovenantSnapshot item : items) {
            PendingCollateralSegment derived = PendingCollateralSegments.newPendingCollateralSegment(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planPendingCollateralSegment(PendingCollateralSegment item) {
        return StrictCovenantPlanPolicies.classifyStrictCovenantPlan(item.effectiveLoad());
    }
}
