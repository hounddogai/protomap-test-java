package com.acme.finance.investor.distribution.manifest;

import com.acme.finance.investor.allocation.snapshot.StrictAllocationRule;
import com.acme.finance.investor.allocation.snapshot.StrictAllocationRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionAuditFromRuleBridge {
    private DistributionAuditFromRuleBridge() {}

    public static Map<String, Double> summarizeStrictAllocationRulesForAudit(List<StrictAllocationRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictAllocationRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionAudit> deriveDistributionAuditsFromRule(List<StrictAllocationRule> items) {
        List<DistributionAudit> out = new ArrayList<>();
        for (StrictAllocationRule item : items) {
            DistributionAudit derived = DistributionAudits.newDistributionAudit(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignDistributionAudit(DistributionAudit item) {
        return StrictAllocationRulePolicies.strictAllocationRuleWeight(1, true);
    }
}
