package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.taxops.provision.group.ProvisionEntry;
import com.acme.finance.taxops.provision.group.ProvisionGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictTaxReturnOverrideFromEntryBridge {
    private StrictTaxReturnOverrideFromEntryBridge() {}

    public static Map<String, Double> summarizeProvisionEntriesForOverride(List<ProvisionEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictTaxReturnOverride> deriveStrictTaxReturnOverridesFromEntry(List<ProvisionEntry> items) {
        List<StrictTaxReturnOverride> out = new ArrayList<>();
        for (ProvisionEntry item : items) {
            StrictTaxReturnOverride derived = StrictTaxReturnOverrides.newStrictTaxReturnOverride(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyStrictTaxReturnOverride(StrictTaxReturnOverride item) {
        return ProvisionGroupPolicies.provisionGroupBucket(item.weightedExposure());
    }
}
