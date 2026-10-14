package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.leasing.amortization.group.AmortizationBudgetPolicies;
import com.acme.finance.leasing.amortization.group.AmortizationDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalGroupFromDigestBridge {
    private RenewalGroupFromDigestBridge() {}

    public static Map<String, Double> summarizeAmortizationDigestsForGroup(List<AmortizationDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AmortizationDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalGroup> deriveRenewalGroupsFromDigest(List<AmortizationDigest> items) {
        List<RenewalGroup> out = new ArrayList<>();
        for (AmortizationDigest item : items) {
            RenewalGroup derived = RenewalGroups.newRenewalGroup(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double estimateRenewalGroup(RenewalGroup item) {
        return AmortizationBudgetPolicies.amortizationBudgetWeight(8, true);
    }
}
