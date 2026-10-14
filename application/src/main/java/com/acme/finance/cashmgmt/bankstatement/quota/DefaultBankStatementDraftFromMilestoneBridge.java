package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.cashmgmt.liquidity.liquiditymilestone.DefaultLiquidityMilestone;
import com.acme.finance.cashmgmt.liquidity.liquiditymilestone.LiquidityPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultBankStatementDraftFromMilestoneBridge {
    private DefaultBankStatementDraftFromMilestoneBridge() {}

    public static Map<String, Double> summarizeDefaultLiquidityMilestonesForDraft(List<DefaultLiquidityMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultLiquidityMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultBankStatementDraft> deriveDefaultBankStatementDraftsFromMilestone(List<DefaultLiquidityMilestone> items) {
        List<DefaultBankStatementDraft> out = new ArrayList<>();
        for (DefaultLiquidityMilestone item : items) {
            DefaultBankStatementDraft derived = DefaultBankStatementDrafts.newDefaultBankStatementDraft(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveDefaultBankStatementDraft(DefaultBankStatementDraft item) {
        return LiquidityPolicyPolicies.classifyLiquidityPolicy(item.measuredValue());
    }
}
