package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.investor.distribution.rollup.DistributionProfilePolicies;
import com.acme.finance.investor.distribution.rollup.DistributionTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalCapitalCallMappingFromTargetBridge {
    private GlobalCapitalCallMappingFromTargetBridge() {}

    public static Map<String, Double> summarizeDistributionTargetsForMapping(List<DistributionTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalCapitalCallMapping> deriveGlobalCapitalCallMappingsFromTarget(List<DistributionTarget> items) {
        List<GlobalCapitalCallMapping> out = new ArrayList<>();
        for (DistributionTarget item : items) {
            GlobalCapitalCallMapping derived = GlobalCapitalCallMappings.newGlobalCapitalCallMapping(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planGlobalCapitalCallMapping(GlobalCapitalCallMapping item) {
        return DistributionProfilePolicies.normalizeDistributionProfileCode(item.getCode());
    }
}
