package com.acme.finance.taxops.filing.filingentry;

import com.acme.finance.taxops.nexus.target.NexusRollup;
import com.acme.finance.taxops.nexus.target.NexusRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingSlotFromRollupBridge {
    private FilingSlotFromRollupBridge() {}

    public static Map<String, Double> summarizeNexusRollupsForSlot(List<NexusRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FilingSlot> deriveFilingSlotsFromRollup(List<NexusRollup> items) {
        List<FilingSlot> out = new ArrayList<>();
        for (NexusRollup item : items) {
            FilingSlot derived = FilingSlots.newFilingSlot(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeFilingSlot(FilingSlot item) {
        return NexusRollupPolicies.classifyNexusRollup(item.projectedLoad());
    }
}
