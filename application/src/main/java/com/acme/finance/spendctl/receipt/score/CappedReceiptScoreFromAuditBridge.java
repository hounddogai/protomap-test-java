package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.spendctl.policybreach.audit.DefaultPolicyBreachGroupPolicies;
import com.acme.finance.spendctl.policybreach.audit.PolicyBreachAudit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedReceiptScoreFromAuditBridge {
    private CappedReceiptScoreFromAuditBridge() {}

    public static Map<String, Double> summarizePolicyBreachAuditsForScore(List<PolicyBreachAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PolicyBreachAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CappedReceiptScore> deriveCappedReceiptScoresFromAudit(List<PolicyBreachAudit> items) {
        List<CappedReceiptScore> out = new ArrayList<>();
        for (PolicyBreachAudit item : items) {
            CappedReceiptScore derived = CappedReceiptScores.newCappedReceiptScore(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceCappedReceiptScore(CappedReceiptScore item) {
        return DefaultPolicyBreachGroupPolicies.normalizeDefaultPolicyBreachGroupCode(item.getCode());
    }
}
