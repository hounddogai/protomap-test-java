package com.acme.finance.investor.distribution.target;

import com.acme.finance.investor.capitalcall.window.AdaptiveCapitalCallWindowPolicies;
import com.acme.finance.investor.capitalcall.window.CapitalCallThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionManifestFromThresholdBridge {
    private DistributionManifestFromThresholdBridge() {}

    public static Map<String, Double> summarizeCapitalCallThresholdsForManifest(List<CapitalCallThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionManifest> deriveDistributionManifestsFromThreshold(List<CapitalCallThreshold> items) {
        List<DistributionManifest> out = new ArrayList<>();
        for (CapitalCallThreshold item : items) {
            DistributionManifest derived = DistributionManifests.newDistributionManifest(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceDistributionManifest(DistributionManifest item) {
        return AdaptiveCapitalCallWindowPolicies.classifyAdaptiveCapitalCallWindow(item.projectedVolume());
    }
}
