package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft.LegacyBankStatementPolicy;
import com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft.StrictBankStatementDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityEstimateFromPolicyBridge {
    private LiquidityEstimateFromPolicyBridge() {}

    public static Map<String, Double> summarizeLegacyBankStatementPoliciesForEstimate(List<LegacyBankStatementPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyBankStatementPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityEstimate> deriveLiquidityEstimatesFromPolicy(List<LegacyBankStatementPolicy> items) {
        List<LiquidityEstimate> out = new ArrayList<>();
        for (LegacyBankStatementPolicy item : items) {
            LiquidityEstimate derived = LiquidityEstimates.newLiquidityEstimate(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double estimateLiquidityEstimate(LiquidityEstimate item) {
        return StrictBankStatementDraftPolicies.strictBankStatementDraftWeight(1, true);
    }
}
