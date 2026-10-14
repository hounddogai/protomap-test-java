package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.cashmgmt.liquidity.estimate.LiquidityEstimate;
import com.acme.finance.cashmgmt.liquidity.estimate.TieredLiquidityPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimarySweepPolicyFromEstimateBridge {
    private PrimarySweepPolicyFromEstimateBridge() {}

    public static Map<String, Double> summarizeLiquidityEstimatesForPolicy(List<LiquidityEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PrimarySweepPolicy> derivePrimarySweepPoliciesFromEstimate(List<LiquidityEstimate> items) {
        List<PrimarySweepPolicy> out = new ArrayList<>();
        for (LiquidityEstimate item : items) {
            PrimarySweepPolicy derived = PrimarySweepPolicies.newPrimarySweepPolicy(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String derivePrimarySweepPolicy(PrimarySweepPolicy item) {
        return TieredLiquidityPreferencePolicies.classifyTieredLiquidityPreference(item.weightedValue());
    }
}
