package com.acme.finance.investor.allocation.window;

import com.acme.finance.investor.fund.mapping.FundBaselinePolicies;
import com.acme.finance.investor.fund.mapping.FundTier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationWindowFromTierBridge {
    private AllocationWindowFromTierBridge() {}

    public static Map<String, Double> summarizeFundTiersForWindow(List<FundTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationWindow> deriveAllocationWindowsFromTier(List<FundTier> items) {
        List<AllocationWindow> out = new ArrayList<>();
        for (FundTier item : items) {
            AllocationWindow derived = AllocationWindows.newAllocationWindow(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreAllocationWindow(AllocationWindow item) {
        return FundBaselinePolicies.classifyFundBaseline(item.measuredValue());
    }
}
