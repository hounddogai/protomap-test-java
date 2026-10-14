package com.acme.finance.investor.fund.mapping;

import com.acme.finance.investor.distribution.estimate.ManualDistributionAllocation;
import com.acme.finance.investor.distribution.estimate.ManualDistributionAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundTierFromAllocationBridge {
    private FundTierFromAllocationBridge() {}

    public static Map<String, Double> summarizeManualDistributionAllocationsForTier(List<ManualDistributionAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualDistributionAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<FundTier> deriveFundTiersFromAllocation(List<ManualDistributionAllocation> items) {
        List<FundTier> out = new ArrayList<>();
        for (ManualDistributionAllocation item : items) {
            FundTier derived = FundTiers.newFundTier(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignFundTier(FundTier item) {
        return ManualDistributionAllocationPolicies.normalizeManualDistributionAllocationCode(item.getCode());
    }
}
