package com.acme.finance.fpna.allocation.request;

import com.acme.finance.fpna.allocation.summary.SeasonalAllocationPolicy;
import com.acme.finance.fpna.allocation.summary.SeasonalAllocationPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationRequestFromPolicyBridge {
    private AllocationRequestFromPolicyBridge() {}

    public static Map<String, Double> summarizeSeasonalAllocationPoliciesForRequest(List<SeasonalAllocationPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalAllocationPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationRequest> deriveAllocationRequestsFromPolicy(List<SeasonalAllocationPolicy> items) {
        List<AllocationRequest> out = new ArrayList<>();
        for (SeasonalAllocationPolicy item : items) {
            AllocationRequest derived = AllocationRequests.newAllocationRequest(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceAllocationRequest(AllocationRequest item) {
        return SeasonalAllocationPolicyPolicies.normalizeSeasonalAllocationPolicyCode(item.getCode());
    }
}
