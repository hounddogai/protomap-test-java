package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.taxops.nexus.schedule.NexusBatch;
import com.acme.finance.taxops.nexus.schedule.PendingNexusMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictWithholdingSlotFromBatchBridge {
    private StrictWithholdingSlotFromBatchBridge() {}

    public static Map<String, Double> summarizeNexusBatchesForSlot(List<NexusBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<StrictWithholdingSlot> deriveStrictWithholdingSlotsFromBatch(List<NexusBatch> items) {
        List<StrictWithholdingSlot> out = new ArrayList<>();
        for (NexusBatch item : items) {
            StrictWithholdingSlot derived = StrictWithholdingSlots.newStrictWithholdingSlot(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileStrictWithholdingSlot(StrictWithholdingSlot item) {
        return PendingNexusMappingPolicies.normalizePendingNexusMappingCode(item.getCode());
    }
}
