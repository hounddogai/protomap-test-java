package com.acme.finance.fpna.variance.variancegroup;

import com.acme.finance.fpna.planversion.tier.CappedPlanVersionItem;
import com.acme.finance.fpna.planversion.tier.PlanVersionMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceClaimFromItemBridge {
    private VarianceClaimFromItemBridge() {}

    public static Map<String, Double> summarizeCappedPlanVersionItemsForClaim(List<CappedPlanVersionItem> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedPlanVersionItem item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceClaim> deriveVarianceClaimsFromItem(List<CappedPlanVersionItem> items) {
        List<VarianceClaim> out = new ArrayList<>();
        for (CappedPlanVersionItem item : items) {
            VarianceClaim derived = VarianceClaims.newVarianceClaim(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitVarianceClaim(VarianceClaim item) {
        return PlanVersionMilestonePolicies.planVersionMilestoneBucket(item.measuredValue());
    }
}
