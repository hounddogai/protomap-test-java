package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.regreport.statutoryreturn.cycle.ManualStatutoryReturnEstimate;
import com.acme.finance.regreport.statutoryreturn.cycle.WeightedStatutoryReturnCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StatutoryReturnProfileFromEstimateBridge {
    private StatutoryReturnProfileFromEstimateBridge() {}

    public static Map<String, Double> summarizeManualStatutoryReturnEstimatesForProfile(List<ManualStatutoryReturnEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualStatutoryReturnEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<StatutoryReturnProfile> deriveStatutoryReturnProfilesFromEstimate(List<ManualStatutoryReturnEstimate> items) {
        List<StatutoryReturnProfile> out = new ArrayList<>();
        for (ManualStatutoryReturnEstimate item : items) {
            StatutoryReturnProfile derived = StatutoryReturnProfiles.newStatutoryReturnProfile(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeStatutoryReturnProfile(StatutoryReturnProfile item) {
        return WeightedStatutoryReturnCyclePolicies.weightedStatutoryReturnCycleBucket(item.projectedLoad());
    }
}
