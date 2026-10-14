package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.cashmgmt.pool.manifest.LegacyPoolManifest;
import com.acme.finance.cashmgmt.pool.manifest.LegacyPoolManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedSweepTemplateFromManifestBridge {
    private CappedSweepTemplateFromManifestBridge() {}

    public static Map<String, Double> summarizeLegacyPoolManifestsForTemplate(List<LegacyPoolManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyPoolManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CappedSweepTemplate> deriveCappedSweepTemplatesFromManifest(List<LegacyPoolManifest> items) {
        List<CappedSweepTemplate> out = new ArrayList<>();
        for (LegacyPoolManifest item : items) {
            CappedSweepTemplate derived = CappedSweepTemplates.newCappedSweepTemplate(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitCappedSweepTemplate(CappedSweepTemplate item) {
        return LegacyPoolManifestPolicies.classifyLegacyPoolManifest(item.weightedVolume());
    }
}
