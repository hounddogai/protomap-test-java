package com.acme.finance.investor.capitalcall.agreement;

import com.acme.finance.investor.allocation.allocationvariance.PrimaryAllocationVariancePolicies;
import com.acme.finance.investor.allocation.allocationvariance.StrictAllocationCycle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CapitalCallWindowFromCycleBridge {
    private CapitalCallWindowFromCycleBridge() {}

    public static Map<String, Double> summarizeStrictAllocationCyclesForWindow(List<StrictAllocationCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictAllocationCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CapitalCallWindow> deriveCapitalCallWindowsFromCycle(List<StrictAllocationCycle> items) {
        List<CapitalCallWindow> out = new ArrayList<>();
        for (StrictAllocationCycle item : items) {
            CapitalCallWindow derived = CapitalCallWindows.newCapitalCallWindow(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileCapitalCallWindow(CapitalCallWindow item) {
        return PrimaryAllocationVariancePolicies.classifyPrimaryAllocationVariance(item.projectedExposure());
    }
}
