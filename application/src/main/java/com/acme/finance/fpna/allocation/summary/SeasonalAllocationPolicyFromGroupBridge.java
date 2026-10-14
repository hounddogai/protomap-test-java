package com.acme.finance.fpna.allocation.summary;

import com.acme.finance.fpna.variance.variancegroup.PrimaryVarianceGroup;
import com.acme.finance.fpna.variance.variancegroup.PrimaryVarianceGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalAllocationPolicyFromGroupBridge {
    private SeasonalAllocationPolicyFromGroupBridge() {}

    public static Map<String, Double> summarizePrimaryVarianceGroupsForPolicy(List<PrimaryVarianceGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryVarianceGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalAllocationPolicy> deriveSeasonalAllocationPoliciesFromGroup(List<PrimaryVarianceGroup> items) {
        List<SeasonalAllocationPolicy> out = new ArrayList<>();
        for (PrimaryVarianceGroup item : items) {
            SeasonalAllocationPolicy derived = SeasonalAllocationPolicies.newSeasonalAllocationPolicy(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchSeasonalAllocationPolicy(SeasonalAllocationPolicy item) {
        return PrimaryVarianceGroupPolicies.classifyPrimaryVarianceGroup(item.effectiveExposure());
    }
}
