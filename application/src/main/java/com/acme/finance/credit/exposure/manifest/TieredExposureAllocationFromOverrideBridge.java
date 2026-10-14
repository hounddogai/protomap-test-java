package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.credit.creditline.lineplan.CappedCreditLineOverride;
import com.acme.finance.credit.creditline.lineplan.CappedCreditLineOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredExposureAllocationFromOverrideBridge {
    private TieredExposureAllocationFromOverrideBridge() {}

    public static Map<String, Double> summarizeCappedCreditLineOverridesForAllocation(List<CappedCreditLineOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedCreditLineOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<TieredExposureAllocation> deriveTieredExposureAllocationsFromOverride(List<CappedCreditLineOverride> items) {
        List<TieredExposureAllocation> out = new ArrayList<>();
        for (CappedCreditLineOverride item : items) {
            TieredExposureAllocation derived = TieredExposureAllocations.newTieredExposureAllocation(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankTieredExposureAllocation(TieredExposureAllocation item) {
        return CappedCreditLineOverridePolicies.cappedCreditLineOverrideBucket(item.netVolume());
    }
}
