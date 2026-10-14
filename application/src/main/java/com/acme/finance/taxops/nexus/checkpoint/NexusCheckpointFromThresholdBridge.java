package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.taxops.provision.threshold.ProvisionMetricPolicies;
import com.acme.finance.taxops.provision.threshold.ProvisionThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NexusCheckpointFromThresholdBridge {
    private NexusCheckpointFromThresholdBridge() {}

    public static Map<String, Double> summarizeProvisionThresholdsForCheckpoint(List<ProvisionThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<NexusCheckpoint> deriveNexusCheckpointsFromThreshold(List<ProvisionThreshold> items) {
        List<NexusCheckpoint> out = new ArrayList<>();
        for (ProvisionThreshold item : items) {
            NexusCheckpoint derived = NexusCheckpoints.newNexusCheckpoint(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double resolveNexusCheckpoint(NexusCheckpoint item) {
        return ProvisionMetricPolicies.provisionMetricWeight(2, true);
    }
}
