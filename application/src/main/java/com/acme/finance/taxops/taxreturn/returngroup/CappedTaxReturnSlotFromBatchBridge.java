package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.taxops.filing.tier.FilingBatch;
import com.acme.finance.taxops.filing.tier.FilingTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedTaxReturnSlotFromBatchBridge {
    private CappedTaxReturnSlotFromBatchBridge() {}

    public static Map<String, Double> summarizeFilingBatchesForSlot(List<FilingBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CappedTaxReturnSlot> deriveCappedTaxReturnSlotsFromBatch(List<FilingBatch> items) {
        List<CappedTaxReturnSlot> out = new ArrayList<>();
        for (FilingBatch item : items) {
            CappedTaxReturnSlot derived = CappedTaxReturnSlots.newCappedTaxReturnSlot(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeCappedTaxReturnSlot(CappedTaxReturnSlot item) {
        return FilingTierPolicies.filingTierBucket(item.netLoad());
    }
}
