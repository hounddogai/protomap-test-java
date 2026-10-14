package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.taxops.taxreturn.recorditem.TaxReturnDraft;
import com.acme.finance.taxops.taxreturn.recorditem.TaxReturnDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyTaxLotSegmentFromDraftBridge {
    private LegacyTaxLotSegmentFromDraftBridge() {}

    public static Map<String, Double> summarizeTaxReturnDraftsForSegment(List<TaxReturnDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyTaxLotSegment> deriveLegacyTaxLotSegmentsFromDraft(List<TaxReturnDraft> items) {
        List<LegacyTaxLotSegment> out = new ArrayList<>();
        for (TaxReturnDraft item : items) {
            LegacyTaxLotSegment derived = LegacyTaxLotSegments.newLegacyTaxLotSegment(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchLegacyTaxLotSegment(LegacyTaxLotSegment item) {
        return TaxReturnDraftPolicies.taxReturnDraftBucket(item.effectiveVolume());
    }
}
