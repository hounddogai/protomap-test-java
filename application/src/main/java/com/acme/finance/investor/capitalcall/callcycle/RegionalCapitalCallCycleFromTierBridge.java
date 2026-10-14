package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.investor.allocation.metric.AllocationTier;
import com.acme.finance.investor.allocation.metric.RegionalAllocationItemPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalCapitalCallCycleFromTierBridge {
    private RegionalCapitalCallCycleFromTierBridge() {}

    public static Map<String, Double> summarizeAllocationTiersForCycle(List<AllocationTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalCapitalCallCycle> deriveRegionalCapitalCallCyclesFromTier(List<AllocationTier> items) {
        List<RegionalCapitalCallCycle> out = new ArrayList<>();
        for (AllocationTier item : items) {
            RegionalCapitalCallCycle derived = RegionalCapitalCallCycles.newRegionalCapitalCallCycle(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double scoreRegionalCapitalCallCycle(RegionalCapitalCallCycle item) {
        return RegionalAllocationItemPolicies.regionalAllocationItemWeight(5, true);
    }
}
