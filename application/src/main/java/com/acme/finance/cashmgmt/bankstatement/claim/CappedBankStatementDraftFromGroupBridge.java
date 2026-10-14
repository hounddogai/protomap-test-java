package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.cashmgmt.liquidity.group.LegacyLiquidityThresholdPolicies;
import com.acme.finance.cashmgmt.liquidity.group.LiquidityGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedBankStatementDraftFromGroupBridge {
    private CappedBankStatementDraftFromGroupBridge() {}

    public static Map<String, Double> summarizeLiquidityGroupsForDraft(List<LiquidityGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CappedBankStatementDraft> deriveCappedBankStatementDraftsFromGroup(List<LiquidityGroup> items) {
        List<CappedBankStatementDraft> out = new ArrayList<>();
        for (LiquidityGroup item : items) {
            CappedBankStatementDraft derived = CappedBankStatementDrafts.newCappedBankStatementDraft(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectCappedBankStatementDraft(CappedBankStatementDraft item) {
        return LegacyLiquidityThresholdPolicies.normalizeLegacyLiquidityThresholdCode(item.getCode());
    }
}
