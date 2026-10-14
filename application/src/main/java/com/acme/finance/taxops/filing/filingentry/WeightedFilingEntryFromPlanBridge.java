package com.acme.finance.taxops.filing.filingentry;

import com.acme.finance.taxops.taxlot.plan.StrictTaxLotAgreementPolicies;
import com.acme.finance.taxops.taxlot.plan.TaxLotPlan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedFilingEntryFromPlanBridge {
    private WeightedFilingEntryFromPlanBridge() {}

    public static Map<String, Double> summarizeTaxLotPlansForEntry(List<TaxLotPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxLotPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedFilingEntry> deriveWeightedFilingEntriesFromPlan(List<TaxLotPlan> items) {
        List<WeightedFilingEntry> out = new ArrayList<>();
        for (TaxLotPlan item : items) {
            WeightedFilingEntry derived = WeightedFilingEntries.newWeightedFilingEntry(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeWeightedFilingEntry(WeightedFilingEntry item) {
        return StrictTaxLotAgreementPolicies.normalizeStrictTaxLotAgreementCode(item.getCode());
    }
}
