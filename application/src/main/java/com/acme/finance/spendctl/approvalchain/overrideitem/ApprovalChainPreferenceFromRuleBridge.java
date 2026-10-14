package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.spendctl.spendlimit.claim.TieredSpendLimitRule;
import com.acme.finance.spendctl.spendlimit.claim.TieredSpendLimitRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainPreferenceFromRuleBridge {
    private ApprovalChainPreferenceFromRuleBridge() {}

    public static Map<String, Double> summarizeTieredSpendLimitRulesForPreference(List<TieredSpendLimitRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredSpendLimitRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainPreference> deriveApprovalChainPreferencesFromRule(List<TieredSpendLimitRule> items) {
        List<ApprovalChainPreference> out = new ArrayList<>();
        for (TieredSpendLimitRule item : items) {
            ApprovalChainPreference derived = ApprovalChainPreferences.newApprovalChainPreference(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyApprovalChainPreference(ApprovalChainPreference item) {
        return TieredSpendLimitRulePolicies.normalizeTieredSpendLimitRuleCode(item.getCode());
    }
}
