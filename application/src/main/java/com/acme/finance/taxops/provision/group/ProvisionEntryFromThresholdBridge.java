package com.acme.finance.taxops.provision.group;

import com.acme.finance.taxops.withholding.manifest.AdaptiveWithholdingManifestPolicies;
import com.acme.finance.taxops.withholding.manifest.AdaptiveWithholdingThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionEntryFromThresholdBridge {
    private ProvisionEntryFromThresholdBridge() {}

    public static Map<String, Double> summarizeAdaptiveWithholdingThresholdsForEntry(List<AdaptiveWithholdingThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveWithholdingThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionEntry> deriveProvisionEntriesFromThreshold(List<AdaptiveWithholdingThreshold> items) {
        List<ProvisionEntry> out = new ArrayList<>();
        for (AdaptiveWithholdingThreshold item : items) {
            ProvisionEntry derived = ProvisionEntries.newProvisionEntry(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyProvisionEntryExtra(ProvisionEntry item) {
        return AdaptiveWithholdingManifestPolicies.normalizeAdaptiveWithholdingManifestCode(item.getCode());
    }
}
