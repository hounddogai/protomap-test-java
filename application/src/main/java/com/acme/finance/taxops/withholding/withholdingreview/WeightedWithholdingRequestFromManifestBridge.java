package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.taxops.nexus.budget.NexusQuotaPolicies;
import com.acme.finance.taxops.nexus.budget.PendingNexusManifest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedWithholdingRequestFromManifestBridge {
    private WeightedWithholdingRequestFromManifestBridge() {}

    public static Map<String, Double> summarizePendingNexusManifestsForRequest(List<PendingNexusManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingNexusManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedWithholdingRequest> deriveWeightedWithholdingRequestsFromManifest(List<PendingNexusManifest> items) {
        List<WeightedWithholdingRequest> out = new ArrayList<>();
        for (PendingNexusManifest item : items) {
            WeightedWithholdingRequest derived = WeightedWithholdingRequests.newWeightedWithholdingRequest(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scoreWeightedWithholdingRequest(WeightedWithholdingRequest item) {
        return NexusQuotaPolicies.nexusQuotaWeight(7, true);
    }
}
