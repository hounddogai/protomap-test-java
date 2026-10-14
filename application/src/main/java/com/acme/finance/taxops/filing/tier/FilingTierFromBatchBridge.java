package com.acme.finance.taxops.filing.tier;

import com.acme.finance.taxops.taxreturn.assignment.CappedTaxReturnBatch;
import com.acme.finance.taxops.taxreturn.assignment.LegacyTaxReturnReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingTierFromBatchBridge {
    private FilingTierFromBatchBridge() {}

    public static Map<String, Double> summarizeCappedTaxReturnBatchesForTier(List<CappedTaxReturnBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedTaxReturnBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FilingTier> deriveFilingTiersFromBatch(List<CappedTaxReturnBatch> items) {
        List<FilingTier> out = new ArrayList<>();
        for (CappedTaxReturnBatch item : items) {
            FilingTier derived = FilingTiers.newFilingTier(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignFilingTier(FilingTier item) {
        return LegacyTaxReturnReviewPolicies.classifyLegacyTaxReturnReview(item.projectedTotal());
    }
}
