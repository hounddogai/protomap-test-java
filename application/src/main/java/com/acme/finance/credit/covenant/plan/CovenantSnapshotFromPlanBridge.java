package com.acme.finance.credit.covenant.plan;

import com.acme.finance.credit.covenant.rollup.CovenantDigestPolicies;
import com.acme.finance.credit.covenant.rollup.CovenantPlan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantSnapshotFromPlanBridge {
    private CovenantSnapshotFromPlanBridge() {}

    public static Map<String, Double> summarizeCovenantPlansForSnapshot(List<CovenantPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantSnapshot> deriveCovenantSnapshotsFromPlan(List<CovenantPlan> items) {
        List<CovenantSnapshot> out = new ArrayList<>();
        for (CovenantPlan item : items) {
            CovenantSnapshot derived = CovenantSnapshots.newCovenantSnapshot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileCovenantSnapshot(CovenantSnapshot item) {
        return CovenantDigestPolicies.classifyCovenantDigest(item.projectedValue());
    }
}
