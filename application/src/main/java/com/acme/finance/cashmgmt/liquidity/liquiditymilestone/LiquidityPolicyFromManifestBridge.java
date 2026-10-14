package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.cashmgmt.sweep.manifest.LenientSweepAssignmentPolicies;
import com.acme.finance.cashmgmt.sweep.manifest.SweepManifest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityPolicyFromManifestBridge {
    private LiquidityPolicyFromManifestBridge() {}

    public static Map<String, Double> summarizeSweepManifestsForPolicy(List<SweepManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityPolicy> deriveLiquidityPoliciesFromManifest(List<SweepManifest> items) {
        List<LiquidityPolicy> out = new ArrayList<>();
        for (SweepManifest item : items) {
            LiquidityPolicy derived = LiquidityPolicies.newLiquidityPolicy(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileLiquidityPolicy(LiquidityPolicy item) {
        return LenientSweepAssignmentPolicies.classifyLenientSweepAssignment(item.adjustedValue());
    }
}
