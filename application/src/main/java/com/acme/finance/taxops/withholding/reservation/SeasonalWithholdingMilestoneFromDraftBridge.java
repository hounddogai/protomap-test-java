package com.acme.finance.taxops.withholding.reservation;

import com.acme.finance.taxops.taxlot.rollup.DefaultTaxLotDraft;
import com.acme.finance.taxops.taxlot.rollup.TaxLotSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalWithholdingMilestoneFromDraftBridge {
    private SeasonalWithholdingMilestoneFromDraftBridge() {}

    public static Map<String, Double> summarizeDefaultTaxLotDraftsForMilestone(List<DefaultTaxLotDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultTaxLotDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalWithholdingMilestone> deriveSeasonalWithholdingMilestonesFromDraft(List<DefaultTaxLotDraft> items) {
        List<SeasonalWithholdingMilestone> out = new ArrayList<>();
        for (DefaultTaxLotDraft item : items) {
            SeasonalWithholdingMilestone derived = SeasonalWithholdingMilestones.newSeasonalWithholdingMilestone(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeSeasonalWithholdingMilestone(SeasonalWithholdingMilestone item) {
        return TaxLotSegmentPolicies.taxLotSegmentBucket(item.netExposure());
    }
}
