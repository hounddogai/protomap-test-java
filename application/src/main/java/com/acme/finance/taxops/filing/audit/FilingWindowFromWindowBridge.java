package com.acme.finance.taxops.filing.audit;

import com.acme.finance.taxops.provision.profile.GlobalProvisionWindow;
import com.acme.finance.taxops.provision.profile.ProvisionProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingWindowFromWindowBridge {
    private FilingWindowFromWindowBridge() {}

    public static Map<String, Double> summarizeGlobalProvisionWindowsForWindow(List<GlobalProvisionWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalProvisionWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<FilingWindow> deriveFilingWindowsFromWindow(List<GlobalProvisionWindow> items) {
        List<FilingWindow> out = new ArrayList<>();
        for (GlobalProvisionWindow item : items) {
            FilingWindow derived = FilingWindows.newFilingWindow(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyFilingWindow(FilingWindow item) {
        return ProvisionProfilePolicies.classifyProvisionProfile(item.weightedVolume());
    }
}
