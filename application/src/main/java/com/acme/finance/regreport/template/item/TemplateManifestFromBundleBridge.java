package com.acme.finance.regreport.template.item;

import com.acme.finance.regreport.statutoryreturn.threshold.StatutoryReturnBundle;
import com.acme.finance.regreport.statutoryreturn.threshold.StatutoryReturnSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateManifestFromBundleBridge {
    private TemplateManifestFromBundleBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnBundlesForManifest(List<StatutoryReturnBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateManifest> deriveTemplateManifestsFromBundle(List<StatutoryReturnBundle> items) {
        List<TemplateManifest> out = new ArrayList<>();
        for (StatutoryReturnBundle item : items) {
            TemplateManifest derived = TemplateManifests.newTemplateManifest(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planTemplateManifest(TemplateManifest item) {
        return StatutoryReturnSegmentPolicies.statutoryReturnSegmentBucket(item.projectedTotal());
    }
}
