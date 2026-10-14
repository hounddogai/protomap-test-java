package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.investor.capitalcall.metric.DefaultCapitalCallDraftPolicies;
import com.acme.finance.investor.capitalcall.metric.PendingCapitalCallOverride;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackDistributionManifestFromOverrideBridge {
    private FallbackDistributionManifestFromOverrideBridge() {}

    public static Map<String, Double> summarizePendingCapitalCallOverridesForManifest(List<PendingCapitalCallOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingCapitalCallOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackDistributionManifest> deriveFallbackDistributionManifestsFromOverride(List<PendingCapitalCallOverride> items) {
        List<FallbackDistributionManifest> out = new ArrayList<>();
        for (PendingCapitalCallOverride item : items) {
            FallbackDistributionManifest derived = FallbackDistributionManifests.newFallbackDistributionManifest(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String deriveFallbackDistributionManifest(FallbackDistributionManifest item) {
        return DefaultCapitalCallDraftPolicies.normalizeDefaultCapitalCallDraftCode(item.getCode());
    }
}
