package com.acme.finance.taxops.nexus.score;

import com.acme.finance.taxops.provision.agreement.PendingProvisionCheckpointPolicies;
import com.acme.finance.taxops.provision.agreement.ProvisionMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedNexusLedgerFromMappingBridge {
    private BatchedNexusLedgerFromMappingBridge() {}

    public static Map<String, Double> summarizeProvisionMappingsForLedger(List<ProvisionMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedNexusLedger> deriveBatchedNexusLedgersFromMapping(List<ProvisionMapping> items) {
        List<BatchedNexusLedger> out = new ArrayList<>();
        for (ProvisionMapping item : items) {
            BatchedNexusLedger derived = BatchedNexusLedgers.newBatchedNexusLedger(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignBatchedNexusLedger(BatchedNexusLedger item) {
        return PendingProvisionCheckpointPolicies.pendingProvisionCheckpointWeight(6, true);
    }
}
