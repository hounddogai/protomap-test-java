package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.taxops.provision.allocation.ProvisionAllocationPolicies;
import com.acme.finance.taxops.provision.allocation.ProvisionCheckpoint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NexusClaimFromCheckpointBridge {
    private NexusClaimFromCheckpointBridge() {}

    public static Map<String, Double> summarizeProvisionCheckpointsForClaim(List<ProvisionCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<NexusClaim> deriveNexusClaimsFromCheckpoint(List<ProvisionCheckpoint> items) {
        List<NexusClaim> out = new ArrayList<>();
        for (ProvisionCheckpoint item : items) {
            NexusClaim derived = NexusClaims.newNexusClaim(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double mergeNexusClaim(NexusClaim item) {
        return ProvisionAllocationPolicies.provisionAllocationWeight(4, true);
    }
}
