package com.acme.finance.taxops.taxreturn.adjustment;

import com.acme.finance.taxops.taxlot.rollup.DefaultTaxLotDraft;
import com.acme.finance.taxops.taxlot.rollup.DefaultTaxLotDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalTaxReturnAdjustmentFromDraftBridge {
    private RegionalTaxReturnAdjustmentFromDraftBridge() {}

    public static Map<String, Double> summarizeDefaultTaxLotDraftsForAdjustment(List<DefaultTaxLotDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultTaxLotDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalTaxReturnAdjustment> deriveRegionalTaxReturnAdjustmentsFromDraft(List<DefaultTaxLotDraft> items) {
        List<RegionalTaxReturnAdjustment> out = new ArrayList<>();
        for (DefaultTaxLotDraft item : items) {
            RegionalTaxReturnAdjustment derived = RegionalTaxReturnAdjustments.newRegionalTaxReturnAdjustment(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double matchRegionalTaxReturnAdjustment(RegionalTaxReturnAdjustment item) {
        return DefaultTaxLotDraftPolicies.defaultTaxLotDraftWeight(5, true);
    }
}
