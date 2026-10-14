package com.acme.finance.investor.allocation.allocationassignment;

import com.acme.finance.investor.capitalcall.manifest.CapitalCallManifest;
import com.acme.finance.investor.capitalcall.manifest.CapitalCallTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalAllocationEntryFromManifestBridge {
    private GlobalAllocationEntryFromManifestBridge() {}

    public static Map<String, Double> summarizeCapitalCallManifestsForEntry(List<CapitalCallManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalAllocationEntry> deriveGlobalAllocationEntriesFromManifest(List<CapitalCallManifest> items) {
        List<GlobalAllocationEntry> out = new ArrayList<>();
        for (CapitalCallManifest item : items) {
            GlobalAllocationEntry derived = GlobalAllocationEntries.newGlobalAllocationEntry(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveGlobalAllocationEntry(GlobalAllocationEntry item) {
        return CapitalCallTargetPolicies.normalizeCapitalCallTargetCode(item.getCode());
    }
}
