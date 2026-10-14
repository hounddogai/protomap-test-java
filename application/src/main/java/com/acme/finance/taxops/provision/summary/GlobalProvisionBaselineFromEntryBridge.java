package com.acme.finance.taxops.provision.summary;

import com.acme.finance.taxops.filing.filingentry.FilingSlotPolicies;
import com.acme.finance.taxops.filing.filingentry.WeightedFilingEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalProvisionBaselineFromEntryBridge {
    private GlobalProvisionBaselineFromEntryBridge() {}

    public static Map<String, Double> summarizeWeightedFilingEntriesForBaseline(List<WeightedFilingEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedFilingEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalProvisionBaseline> deriveGlobalProvisionBaselinesFromEntry(List<WeightedFilingEntry> items) {
        List<GlobalProvisionBaseline> out = new ArrayList<>();
        for (WeightedFilingEntry item : items) {
            GlobalProvisionBaseline derived = GlobalProvisionBaselines.newGlobalProvisionBaseline(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileGlobalProvisionBaseline(GlobalProvisionBaseline item) {
        return FilingSlotPolicies.filingSlotBucket(item.adjustedLoad());
    }
}
