package com.acme.finance.revrec.standaloneprice.manifest;

import com.acme.finance.revrec.billing.score.BillingScore;
import com.acme.finance.revrec.billing.score.BillingScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedStandalonePriceClaimFromScoreBridge {
    private CappedStandalonePriceClaimFromScoreBridge() {}

    public static Map<String, Double> summarizeBillingScoresForClaim(List<BillingScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CappedStandalonePriceClaim> deriveCappedStandalonePriceClaimsFromScore(List<BillingScore> items) {
        List<CappedStandalonePriceClaim> out = new ArrayList<>();
        for (BillingScore item : items) {
            CappedStandalonePriceClaim derived = CappedStandalonePriceClaims.newCappedStandalonePriceClaim(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateCappedStandalonePriceClaim(CappedStandalonePriceClaim item) {
        return BillingScorePolicies.billingScoreBucket(item.weightedExposure());
    }
}
