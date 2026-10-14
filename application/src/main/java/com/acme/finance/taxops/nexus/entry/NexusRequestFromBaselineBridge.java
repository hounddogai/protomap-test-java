package com.acme.finance.taxops.nexus.entry;

import com.acme.finance.taxops.nexus.baseline.NexusBaseline;
import com.acme.finance.taxops.nexus.baseline.NexusSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NexusRequestFromBaselineBridge {
    private NexusRequestFromBaselineBridge() {}

    public static Map<String, Double> summarizeNexusBaselinesForRequest(List<NexusBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<NexusRequest> deriveNexusRequestsFromBaseline(List<NexusBaseline> items) {
        List<NexusRequest> out = new ArrayList<>();
        for (NexusBaseline item : items) {
            NexusRequest derived = NexusRequests.newNexusRequest(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileNexusRequest(NexusRequest item) {
        return NexusSegmentPolicies.nexusSegmentBucket(item.netValue());
    }
}
