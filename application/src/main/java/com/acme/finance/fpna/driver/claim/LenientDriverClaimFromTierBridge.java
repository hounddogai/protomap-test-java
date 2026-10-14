package com.acme.finance.fpna.driver.claim;

import com.acme.finance.fpna.driver.tier.PrimaryDriverOverridePolicies;
import com.acme.finance.fpna.driver.tier.WeightedDriverTier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientDriverClaimFromTierBridge {
    private LenientDriverClaimFromTierBridge() {}

    public static Map<String, Double> summarizeWeightedDriverTiersForClaim(List<WeightedDriverTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedDriverTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientDriverClaim> deriveLenientDriverClaimsFromTier(List<WeightedDriverTier> items) {
        List<LenientDriverClaim> out = new ArrayList<>();
        for (WeightedDriverTier item : items) {
            LenientDriverClaim derived = LenientDriverClaims.newLenientDriverClaim(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyLenientDriverClaimExtra(LenientDriverClaim item) {
        return PrimaryDriverOverridePolicies.primaryDriverOverrideBucket(item.weightedVolume());
    }
}
