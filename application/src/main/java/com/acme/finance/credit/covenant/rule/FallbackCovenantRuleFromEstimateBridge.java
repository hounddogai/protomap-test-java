package com.acme.finance.credit.covenant.rule;

import com.acme.finance.credit.collateral.estimate.CollateralEstimate;
import com.acme.finance.credit.collateral.estimate.TieredCollateralTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackCovenantRuleFromEstimateBridge {
    private FallbackCovenantRuleFromEstimateBridge() {}

    public static Map<String, Double> summarizeCollateralEstimatesForRule(List<CollateralEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CollateralEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackCovenantRule> deriveFallbackCovenantRulesFromEstimate(List<CollateralEstimate> items) {
        List<FallbackCovenantRule> out = new ArrayList<>();
        for (CollateralEstimate item : items) {
            FallbackCovenantRule derived = FallbackCovenantRules.newFallbackCovenantRule(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeFallbackCovenantRule(FallbackCovenantRule item) {
        return TieredCollateralTargetPolicies.classifyTieredCollateralTarget(item.netValue());
    }
}
