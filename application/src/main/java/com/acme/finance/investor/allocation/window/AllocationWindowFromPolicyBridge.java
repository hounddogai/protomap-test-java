package com.acme.finance.investor.allocation.window;

import com.acme.finance.investor.nav.digest.NavPolicy;
import com.acme.finance.investor.nav.digest.RollingNavDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationWindowFromPolicyBridge {
    private AllocationWindowFromPolicyBridge() {}

    public static Map<String, Double> summarizeNavPoliciesForWindow(List<NavPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NavPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationWindow> deriveAllocationWindowsFromPolicy(List<NavPolicy> items) {
        List<AllocationWindow> out = new ArrayList<>();
        for (NavPolicy item : items) {
            AllocationWindow derived = AllocationWindows.newAllocationWindow(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyAllocationWindow(AllocationWindow item) {
        return RollingNavDigestPolicies.normalizeRollingNavDigestCode(item.getCode());
    }
}
