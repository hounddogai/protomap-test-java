package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.cashmgmt.liquidity.draft.LiquidityAuditPolicies;
import com.acme.finance.cashmgmt.liquidity.draft.LiquidityDraft;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityGroupFromDraftBridge {
    private LiquidityGroupFromDraftBridge() {}

    public static Map<String, Double> summarizeLiquidityDraftsForGroup(List<LiquidityDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityGroup> deriveLiquidityGroupsFromDraft(List<LiquidityDraft> items) {
        List<LiquidityGroup> out = new ArrayList<>();
        for (LiquidityDraft item : items) {
            LiquidityGroup derived = LiquidityGroups.newLiquidityGroup(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double deriveLiquidityGroup(LiquidityGroup item) {
        return LiquidityAuditPolicies.liquidityAuditWeight(2, true);
    }
}
