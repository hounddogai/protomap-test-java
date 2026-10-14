package com.acme.finance.investor.nav.window;

import com.acme.finance.investor.allocation.variance.AllocationCycle;
import com.acme.finance.investor.allocation.variance.AllocationNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingNavWindowFromCycleBridge {
    private RollingNavWindowFromCycleBridge() {}

    public static Map<String, Double> summarizeAllocationCyclesForWindow(List<AllocationCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RollingNavWindow> deriveRollingNavWindowsFromCycle(List<AllocationCycle> items) {
        List<RollingNavWindow> out = new ArrayList<>();
        for (AllocationCycle item : items) {
            RollingNavWindow derived = RollingNavWindows.newRollingNavWindow(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchRollingNavWindow(RollingNavWindow item) {
        return AllocationNoticePolicies.normalizeAllocationNoticeCode(item.getCode());
    }
}
