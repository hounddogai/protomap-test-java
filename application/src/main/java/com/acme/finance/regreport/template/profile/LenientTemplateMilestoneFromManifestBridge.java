package com.acme.finance.regreport.template.profile;

import com.acme.finance.regreport.template.manifest.FallbackTemplateManifest;
import com.acme.finance.regreport.template.manifest.RegionalTemplateTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientTemplateMilestoneFromManifestBridge {
    private LenientTemplateMilestoneFromManifestBridge() {}

    public static Map<String, Double> summarizeFallbackTemplateManifestsForMilestone(List<FallbackTemplateManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackTemplateManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientTemplateMilestone> deriveLenientTemplateMilestonesFromManifest(List<FallbackTemplateManifest> items) {
        List<LenientTemplateMilestone> out = new ArrayList<>();
        for (FallbackTemplateManifest item : items) {
            LenientTemplateMilestone derived = LenientTemplateMilestones.newLenientTemplateMilestone(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeLenientTemplateMilestone(LenientTemplateMilestone item) {
        return RegionalTemplateTierPolicies.regionalTemplateTierBucket(item.effectiveValue());
    }
}
