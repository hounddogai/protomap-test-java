package com.acme.finance.revrec.standaloneprice.manifest;

import com.acme.finance.revrec.performanceobligation.template.PerformanceObligationOverridePolicies;
import com.acme.finance.revrec.performanceobligation.template.PerformanceObligationQuota;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedStandalonePriceClaimFromQuotaBridge {
    private CappedStandalonePriceClaimFromQuotaBridge() {}

    public static Map<String, Double> summarizePerformanceObligationQuotasForClaim(List<PerformanceObligationQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PerformanceObligationQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CappedStandalonePriceClaim> deriveCappedStandalonePriceClaimsFromQuota(List<PerformanceObligationQuota> items) {
        List<CappedStandalonePriceClaim> out = new ArrayList<>();
        for (PerformanceObligationQuota item : items) {
            CappedStandalonePriceClaim derived = CappedStandalonePriceClaims.newCappedStandalonePriceClaim(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyCappedStandalonePriceClaim(CappedStandalonePriceClaim item) {
        return PerformanceObligationOverridePolicies.performanceObligationOverrideBucket(item.weightedExposure());
    }
}
