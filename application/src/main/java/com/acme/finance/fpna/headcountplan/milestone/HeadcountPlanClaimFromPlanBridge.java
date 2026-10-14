package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.fpna.allocation.plan.AllocationPlan;
import com.acme.finance.fpna.allocation.plan.AllocationSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class HeadcountPlanClaimFromPlanBridge {
    private HeadcountPlanClaimFromPlanBridge() {}

    public static Map<String, Double> summarizeAllocationPlansForClaim(List<AllocationPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<HeadcountPlanClaim> deriveHeadcountPlanClaimsFromPlan(List<AllocationPlan> items) {
        List<HeadcountPlanClaim> out = new ArrayList<>();
        for (AllocationPlan item : items) {
            HeadcountPlanClaim derived = HeadcountPlanClaims.newHeadcountPlanClaim(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeHeadcountPlanClaim(HeadcountPlanClaim item) {
        return AllocationSummaryPolicies.normalizeAllocationSummaryCode(item.getCode());
    }
}
