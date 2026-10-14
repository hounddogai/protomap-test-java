package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.credit.creditline.milestone.CreditLineRule;
import com.acme.finance.credit.creditline.milestone.CreditLineRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredCollateralTargetFromRuleBridge {
    private TieredCollateralTargetFromRuleBridge() {}

    public static Map<String, Double> summarizeCreditLineRulesForTarget(List<CreditLineRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TieredCollateralTarget> deriveTieredCollateralTargetsFromRule(List<CreditLineRule> items) {
        List<TieredCollateralTarget> out = new ArrayList<>();
        for (CreditLineRule item : items) {
            TieredCollateralTarget derived = TieredCollateralTargets.newTieredCollateralTarget(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectTieredCollateralTarget(TieredCollateralTarget item) {
        return CreditLineRulePolicies.normalizeCreditLineRuleCode(item.getCode());
    }
}
