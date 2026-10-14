package com.acme.finance.taxops.nexus.score;

import com.acme.finance.taxops.nexus.template.NexusMetricPolicies;
import com.acme.finance.taxops.nexus.template.PendingNexusTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedNexusLedgerFromTemplateBridge {
    private BatchedNexusLedgerFromTemplateBridge() {}

    public static Map<String, Double> summarizePendingNexusTemplatesForLedger(List<PendingNexusTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingNexusTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedNexusLedger> deriveBatchedNexusLedgersFromTemplate(List<PendingNexusTemplate> items) {
        List<BatchedNexusLedger> out = new ArrayList<>();
        for (PendingNexusTemplate item : items) {
            BatchedNexusLedger derived = BatchedNexusLedgers.newBatchedNexusLedger(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double resolveBatchedNexusLedger(BatchedNexusLedger item) {
        return NexusMetricPolicies.nexusMetricWeight(5, true);
    }
}
