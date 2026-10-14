package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.spendctl.spendlimit.rule.GlobalSpendLimitRequestPolicies;
import com.acme.finance.spendctl.spendlimit.rule.SpendLimitRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainPolicyFromRuleBridge {
    private ApprovalChainPolicyFromRuleBridge() {}

    public static Map<String, Double> summarizeSpendLimitRulesForPolicy(List<SpendLimitRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SpendLimitRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainPolicy> deriveApprovalChainPoliciesFromRule(List<SpendLimitRule> items) {
        List<ApprovalChainPolicy> out = new ArrayList<>();
        for (SpendLimitRule item : items) {
            ApprovalChainPolicy derived = ApprovalChainPolicies.newApprovalChainPolicy(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeApprovalChainPolicy(ApprovalChainPolicy item) {
        return GlobalSpendLimitRequestPolicies.normalizeGlobalSpendLimitRequestCode(item.getCode());
    }
}
