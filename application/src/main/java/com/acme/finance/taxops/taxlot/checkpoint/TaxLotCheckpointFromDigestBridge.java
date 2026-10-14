package com.acme.finance.taxops.taxlot.checkpoint;

import com.acme.finance.taxops.nexus.digest.NexusDigest;
import com.acme.finance.taxops.nexus.digest.NexusDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotCheckpointFromDigestBridge {
    private TaxLotCheckpointFromDigestBridge() {}

    public static Map<String, Double> summarizeNexusDigestsForCheckpoint(List<NexusDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotCheckpoint> deriveTaxLotCheckpointsFromDigest(List<NexusDigest> items) {
        List<TaxLotCheckpoint> out = new ArrayList<>();
        for (NexusDigest item : items) {
            TaxLotCheckpoint derived = TaxLotCheckpoints.newTaxLotCheckpoint(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeTaxLotCheckpoint(TaxLotCheckpoint item) {
        return NexusDigestPolicies.normalizeNexusDigestCode(item.getCode());
    }
}
