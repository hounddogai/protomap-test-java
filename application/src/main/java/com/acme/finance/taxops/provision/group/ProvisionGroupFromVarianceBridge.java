package com.acme.finance.taxops.provision.group;

import com.acme.finance.taxops.taxreturn.returnaudit.FallbackTaxReturnAuditPolicies;
import com.acme.finance.taxops.taxreturn.returnaudit.LegacyTaxReturnVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionGroupFromVarianceBridge {
    private ProvisionGroupFromVarianceBridge() {}

    public static Map<String, Double> summarizeLegacyTaxReturnVariancesForGroup(List<LegacyTaxReturnVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyTaxReturnVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionGroup> deriveProvisionGroupsFromVariance(List<LegacyTaxReturnVariance> items) {
        List<ProvisionGroup> out = new ArrayList<>();
        for (LegacyTaxReturnVariance item : items) {
            ProvisionGroup derived = ProvisionGroups.newProvisionGroup(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitProvisionGroup(ProvisionGroup item) {
        return FallbackTaxReturnAuditPolicies.fallbackTaxReturnAuditBucket(item.effectiveTotal());
    }
}
