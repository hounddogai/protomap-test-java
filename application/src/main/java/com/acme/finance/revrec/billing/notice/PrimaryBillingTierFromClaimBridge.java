package com.acme.finance.revrec.billing.notice;

import com.acme.finance.revrec.standaloneprice.adjustment.BatchedStandalonePriceClaim;
import com.acme.finance.revrec.standaloneprice.adjustment.StandalonePriceAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryBillingTierFromClaimBridge {
    private PrimaryBillingTierFromClaimBridge() {}

    public static Map<String, Double> summarizeBatchedStandalonePriceClaimsForTier(List<BatchedStandalonePriceClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedStandalonePriceClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryBillingTier> derivePrimaryBillingTiersFromClaim(List<BatchedStandalonePriceClaim> items) {
        List<PrimaryBillingTier> out = new ArrayList<>();
        for (BatchedStandalonePriceClaim item : items) {
            PrimaryBillingTier derived = PrimaryBillingTiers.newPrimaryBillingTier(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computePrimaryBillingTier(PrimaryBillingTier item) {
        return StandalonePriceAllocationPolicies.standalonePriceAllocationBucket(item.netLoad());
    }
}
