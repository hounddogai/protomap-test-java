package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.taxops.filing.cycle.FilingQuota;
import com.acme.finance.taxops.filing.cycle.GlobalFilingCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnAdjustmentFromQuotaBridge {
    private TaxReturnAdjustmentFromQuotaBridge() {}

    public static Map<String, Double> summarizeFilingQuotasForAdjustment(List<FilingQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnAdjustment> deriveTaxReturnAdjustmentsFromQuota(List<FilingQuota> items) {
        List<TaxReturnAdjustment> out = new ArrayList<>();
        for (FilingQuota item : items) {
            TaxReturnAdjustment derived = TaxReturnAdjustments.newTaxReturnAdjustment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeTaxReturnAdjustment(TaxReturnAdjustment item) {
        return GlobalFilingCyclePolicies.normalizeGlobalFilingCycleCode(item.getCode());
    }
}
