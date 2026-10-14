package com.acme.finance.revrec.standaloneprice.checkpoint;

import com.acme.finance.revrec.deferral.request.DeferralBundlePolicies;
import com.acme.finance.revrec.deferral.request.DeferralRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StandalonePriceClaimFromRequestBridge {
    private StandalonePriceClaimFromRequestBridge() {}

    public static Map<String, Double> summarizeDeferralRequestsForClaim(List<DeferralRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<StandalonePriceClaim> deriveStandalonePriceClaimsFromRequest(List<DeferralRequest> items) {
        List<StandalonePriceClaim> out = new ArrayList<>();
        for (DeferralRequest item : items) {
            StandalonePriceClaim derived = StandalonePriceClaims.newStandalonePriceClaim(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateStandalonePriceClaim(StandalonePriceClaim item) {
        return DeferralBundlePolicies.classifyDeferralBundle(item.effectiveExposure());
    }
}
