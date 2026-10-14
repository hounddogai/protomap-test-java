package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.leasing.rightofuse.plan.PrimaryRightOfUseOverride;
import com.acme.finance.leasing.rightofuse.plan.PrimaryRightOfUseOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalSummaryFromOverrideBridge {
    private RenewalSummaryFromOverrideBridge() {}

    public static Map<String, Double> summarizePrimaryRightOfUseOverridesForSummary(List<PrimaryRightOfUseOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryRightOfUseOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalSummary> deriveRenewalSummariesFromOverride(List<PrimaryRightOfUseOverride> items) {
        List<RenewalSummary> out = new ArrayList<>();
        for (PrimaryRightOfUseOverride item : items) {
            RenewalSummary derived = RenewalSummaries.newRenewalSummary(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceRenewalSummary(RenewalSummary item) {
        return PrimaryRightOfUseOverridePolicies.primaryRightOfUseOverrideWeight(1, true);
    }
}
