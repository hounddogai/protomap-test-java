package com.acme.finance.spendctl.spendlimit.claim;

import com.acme.finance.spendctl.approvalchain.checkpoint.ApprovalChainCheckpoint;
import com.acme.finance.spendctl.approvalchain.checkpoint.ApprovalChainTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredSpendLimitRuleFromCheckpointBridge {
    private TieredSpendLimitRuleFromCheckpointBridge() {}

    public static Map<String, Double> summarizeApprovalChainCheckpointsForRule(List<ApprovalChainCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TieredSpendLimitRule> deriveTieredSpendLimitRulesFromCheckpoint(List<ApprovalChainCheckpoint> items) {
        List<TieredSpendLimitRule> out = new ArrayList<>();
        for (ApprovalChainCheckpoint item : items) {
            TieredSpendLimitRule derived = TieredSpendLimitRules.newTieredSpendLimitRule(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double matchTieredSpendLimitRule(TieredSpendLimitRule item) {
        return ApprovalChainTemplatePolicies.approvalChainTemplateWeight(9, true);
    }
}
