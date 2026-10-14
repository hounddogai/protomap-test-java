package com.acme.finance.taxops.withholding.profile;

import com.acme.finance.taxops.taxlot.entry.PendingTaxLotSegment;
import com.acme.finance.taxops.taxlot.entry.TaxLotEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictWithholdingProfileFromSegmentBridge {
    private StrictWithholdingProfileFromSegmentBridge() {}

    public static Map<String, Double> summarizePendingTaxLotSegmentsForProfile(List<PendingTaxLotSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingTaxLotSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictWithholdingProfile> deriveStrictWithholdingProfilesFromSegment(List<PendingTaxLotSegment> items) {
        List<StrictWithholdingProfile> out = new ArrayList<>();
        for (PendingTaxLotSegment item : items) {
            StrictWithholdingProfile derived = StrictWithholdingProfiles.newStrictWithholdingProfile(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double resolveStrictWithholdingProfile(StrictWithholdingProfile item) {
        return TaxLotEntryPolicies.taxLotEntryWeight(8, true);
    }
}
