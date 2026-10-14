package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.investor.distribution.distributionmanifest.DistributionEntry;
import com.acme.finance.investor.distribution.distributionmanifest.LegacyDistributionEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalCommitmentMappingFromEntryBridge {
    private GlobalCommitmentMappingFromEntryBridge() {}

    public static Map<String, Double> summarizeDistributionEntriesForMapping(List<DistributionEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalCommitmentMapping> deriveGlobalCommitmentMappingsFromEntry(List<DistributionEntry> items) {
        List<GlobalCommitmentMapping> out = new ArrayList<>();
        for (DistributionEntry item : items) {
            GlobalCommitmentMapping derived = GlobalCommitmentMappings.newGlobalCommitmentMapping(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeGlobalCommitmentMapping(GlobalCommitmentMapping item) {
        return LegacyDistributionEstimatePolicies.normalizeLegacyDistributionEstimateCode(item.getCode());
    }
}
