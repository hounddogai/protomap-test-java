package com.acme.finance.taxops.nexus.plan;

import com.acme.finance.taxops.taxlot.exception.TaxLotDraftPolicies;
import com.acme.finance.taxops.taxlot.exception.TaxLotReview;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NexusMappingFromReviewBridge {
    private NexusMappingFromReviewBridge() {}

    public static Map<String, Double> summarizeTaxLotReviewsForMapping(List<TaxLotReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxLotReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<NexusMapping> deriveNexusMappingsFromReview(List<TaxLotReview> items) {
        List<NexusMapping> out = new ArrayList<>();
        for (TaxLotReview item : items) {
            NexusMapping derived = NexusMappings.newNexusMapping(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planNexusMapping(NexusMapping item) {
        return TaxLotDraftPolicies.taxLotDraftWeight(6, true);
    }
}
