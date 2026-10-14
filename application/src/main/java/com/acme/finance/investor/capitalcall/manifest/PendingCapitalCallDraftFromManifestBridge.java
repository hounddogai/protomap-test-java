package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.investor.distribution.batch.FallbackDistributionOverridePolicies;
import com.acme.finance.investor.distribution.batch.RegionalDistributionManifest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingCapitalCallDraftFromManifestBridge {
    private PendingCapitalCallDraftFromManifestBridge() {}

    public static Map<String, Double> summarizeRegionalDistributionManifestsForDraft(List<RegionalDistributionManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalDistributionManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<PendingCapitalCallDraft> derivePendingCapitalCallDraftsFromManifest(List<RegionalDistributionManifest> items) {
        List<PendingCapitalCallDraft> out = new ArrayList<>();
        for (RegionalDistributionManifest item : items) {
            PendingCapitalCallDraft derived = PendingCapitalCallDrafts.newPendingCapitalCallDraft(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planPendingCapitalCallDraft(PendingCapitalCallDraft item) {
        return FallbackDistributionOverridePolicies.classifyFallbackDistributionOverride(item.effectiveLoad());
    }
}
