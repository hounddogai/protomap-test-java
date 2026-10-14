package com.acme.finance.taxops.nexus.overrideitem;

import com.acme.finance.taxops.nexus.recorditem.DefaultNexusBatch;
import com.acme.finance.taxops.nexus.recorditem.FallbackNexusLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedNexusProfileFromBatchBridge {
    private BatchedNexusProfileFromBatchBridge() {}

    public static Map<String, Double> summarizeDefaultNexusBatchesForProfile(List<DefaultNexusBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultNexusBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedNexusProfile> deriveBatchedNexusProfilesFromBatch(List<DefaultNexusBatch> items) {
        List<BatchedNexusProfile> out = new ArrayList<>();
        for (DefaultNexusBatch item : items) {
            BatchedNexusProfile derived = BatchedNexusProfiles.newBatchedNexusProfile(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchBatchedNexusProfile(BatchedNexusProfile item) {
        return FallbackNexusLedgerPolicies.normalizeFallbackNexusLedgerCode(item.getCode());
    }
}
