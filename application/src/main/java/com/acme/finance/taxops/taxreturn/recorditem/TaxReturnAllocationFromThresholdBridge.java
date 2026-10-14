package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.taxops.taxlot.preference.PrimaryTaxLotThreshold;
import com.acme.finance.taxops.taxlot.preference.SeasonalTaxLotForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnAllocationFromThresholdBridge {
    private TaxReturnAllocationFromThresholdBridge() {}

    public static Map<String, Double> summarizePrimaryTaxLotThresholdsForAllocation(List<PrimaryTaxLotThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryTaxLotThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnAllocation> deriveTaxReturnAllocationsFromThreshold(List<PrimaryTaxLotThreshold> items) {
        List<TaxReturnAllocation> out = new ArrayList<>();
        for (PrimaryTaxLotThreshold item : items) {
            TaxReturnAllocation derived = TaxReturnAllocations.newTaxReturnAllocation(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double resolveTaxReturnAllocation(TaxReturnAllocation item) {
        return SeasonalTaxLotForecastPolicies.seasonalTaxLotForecastWeight(1, true);
    }
}
