package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.taxops.provision.summary.ProvisionEstimate;
import com.acme.finance.taxops.provision.summary.StrictProvisionSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingNexusManifestFromEstimateBridge {
    private PendingNexusManifestFromEstimateBridge() {}

    public static Map<String, Double> summarizeProvisionEstimatesForManifest(List<ProvisionEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PendingNexusManifest> derivePendingNexusManifestsFromEstimate(List<ProvisionEstimate> items) {
        List<PendingNexusManifest> out = new ArrayList<>();
        for (ProvisionEstimate item : items) {
            PendingNexusManifest derived = PendingNexusManifests.newPendingNexusManifest(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scorePendingNexusManifest(PendingNexusManifest item) {
        return StrictProvisionSummaryPolicies.normalizeStrictProvisionSummaryCode(item.getCode());
    }
}
