package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.credit.rating.exception.AdaptiveRatingPlanPolicies;
import com.acme.finance.credit.rating.exception.BatchedRatingBatch;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveCollateralClaimFromBatchBridge {
    private AdaptiveCollateralClaimFromBatchBridge() {}

    public static Map<String, Double> summarizeBatchedRatingBatchesForClaim(List<BatchedRatingBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedRatingBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveCollateralClaim> deriveAdaptiveCollateralClaimsFromBatch(List<BatchedRatingBatch> items) {
        List<AdaptiveCollateralClaim> out = new ArrayList<>();
        for (BatchedRatingBatch item : items) {
            AdaptiveCollateralClaim derived = AdaptiveCollateralClaims.newAdaptiveCollateralClaim(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceAdaptiveCollateralClaim(AdaptiveCollateralClaim item) {
        return AdaptiveRatingPlanPolicies.normalizeAdaptiveRatingPlanCode(item.getCode());
    }
}
