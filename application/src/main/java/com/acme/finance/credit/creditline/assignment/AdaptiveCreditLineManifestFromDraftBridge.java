package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.credit.limitbreach.recorditem.LimitBreachDraft;
import com.acme.finance.credit.limitbreach.recorditem.LimitBreachDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveCreditLineManifestFromDraftBridge {
    private AdaptiveCreditLineManifestFromDraftBridge() {}

    public static Map<String, Double> summarizeLimitBreachDraftsForManifest(List<LimitBreachDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveCreditLineManifest> deriveAdaptiveCreditLineManifestsFromDraft(List<LimitBreachDraft> items) {
        List<AdaptiveCreditLineManifest> out = new ArrayList<>();
        for (LimitBreachDraft item : items) {
            AdaptiveCreditLineManifest derived = AdaptiveCreditLineManifests.newAdaptiveCreditLineManifest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreAdaptiveCreditLineManifest(AdaptiveCreditLineManifest item) {
        return LimitBreachDraftPolicies.normalizeLimitBreachDraftCode(item.getCode());
    }
}
