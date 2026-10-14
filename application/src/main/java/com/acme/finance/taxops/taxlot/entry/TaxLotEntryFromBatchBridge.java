package com.acme.finance.taxops.taxlot.entry;

import com.acme.finance.taxops.filing.tier.FilingBatch;
import com.acme.finance.taxops.filing.tier.FilingTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotEntryFromBatchBridge {
    private TaxLotEntryFromBatchBridge() {}

    public static Map<String, Double> summarizeFilingBatchesForEntry(List<FilingBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotEntry> deriveTaxLotEntriesFromBatch(List<FilingBatch> items) {
        List<TaxLotEntry> out = new ArrayList<>();
        for (FilingBatch item : items) {
            TaxLotEntry derived = TaxLotEntries.newTaxLotEntry(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double classifyTaxLotEntry(TaxLotEntry item) {
        return FilingTierPolicies.filingTierWeight(1, true);
    }
}
