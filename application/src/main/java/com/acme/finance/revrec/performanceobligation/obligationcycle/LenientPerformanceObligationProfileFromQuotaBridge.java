package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.revrec.standaloneprice.pricemanifest.AdaptiveStandalonePriceQuota;
import com.acme.finance.revrec.standaloneprice.pricemanifest.LenientStandalonePriceManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientPerformanceObligationProfileFromQuotaBridge {
    private LenientPerformanceObligationProfileFromQuotaBridge() {}

    public static Map<String, Double> summarizeAdaptiveStandalonePriceQuotasForProfile(List<AdaptiveStandalonePriceQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveStandalonePriceQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LenientPerformanceObligationProfile> deriveLenientPerformanceObligationProfilesFromQuota(List<AdaptiveStandalonePriceQuota> items) {
        List<LenientPerformanceObligationProfile> out = new ArrayList<>();
        for (AdaptiveStandalonePriceQuota item : items) {
            LenientPerformanceObligationProfile derived = LenientPerformanceObligationProfiles.newLenientPerformanceObligationProfile(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateLenientPerformanceObligationProfile(LenientPerformanceObligationProfile item) {
        return LenientStandalonePriceManifestPolicies.lenientStandalonePriceManifestBucket(item.adjustedTotal());
    }
}
