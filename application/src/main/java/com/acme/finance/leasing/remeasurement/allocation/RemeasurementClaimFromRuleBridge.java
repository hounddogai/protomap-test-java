package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.leasing.lease.rule.DefaultLeaseRule;
import com.acme.finance.leasing.lease.rule.DefaultLeaseRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RemeasurementClaimFromRuleBridge {
    private RemeasurementClaimFromRuleBridge() {}

    public static Map<String, Double> summarizeDefaultLeaseRulesForClaim(List<DefaultLeaseRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultLeaseRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RemeasurementClaim> deriveRemeasurementClaimsFromRule(List<DefaultLeaseRule> items) {
        List<RemeasurementClaim> out = new ArrayList<>();
        for (DefaultLeaseRule item : items) {
            RemeasurementClaim derived = RemeasurementClaims.newRemeasurementClaim(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignRemeasurementClaim(RemeasurementClaim item) {
        return DefaultLeaseRulePolicies.normalizeDefaultLeaseRuleCode(item.getCode());
    }
}
