package com.acme.finance.investor.fund.snapshot;

import com.acme.finance.investor.allocation.profile.AllocationProfilePolicies;
import com.acme.finance.investor.allocation.profile.LegacyAllocationMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyFundTargetFromMappingBridge {
    private LegacyFundTargetFromMappingBridge() {}

    public static Map<String, Double> summarizeLegacyAllocationMappingsForTarget(List<LegacyAllocationMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyAllocationMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyFundTarget> deriveLegacyFundTargetsFromMapping(List<LegacyAllocationMapping> items) {
        List<LegacyFundTarget> out = new ArrayList<>();
        for (LegacyAllocationMapping item : items) {
            LegacyFundTarget derived = LegacyFundTargets.newLegacyFundTarget(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchLegacyFundTarget(LegacyFundTarget item) {
        return AllocationProfilePolicies.classifyAllocationProfile(item.effectiveVolume());
    }
}
