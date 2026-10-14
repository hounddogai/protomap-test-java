package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.credit.exposure.overrideitem.ExposureOverridePolicies;
import com.acme.finance.credit.exposure.overrideitem.ExposureTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantManifestFromTemplateBridge {
    private CovenantManifestFromTemplateBridge() {}

    public static Map<String, Double> summarizeExposureTemplatesForManifest(List<ExposureTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantManifest> deriveCovenantManifestsFromTemplate(List<ExposureTemplate> items) {
        List<CovenantManifest> out = new ArrayList<>();
        for (ExposureTemplate item : items) {
            CovenantManifest derived = CovenantManifests.newCovenantManifest(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeCovenantManifest(CovenantManifest item) {
        return ExposureOverridePolicies.classifyExposureOverride(item.netTotal());
    }
}
