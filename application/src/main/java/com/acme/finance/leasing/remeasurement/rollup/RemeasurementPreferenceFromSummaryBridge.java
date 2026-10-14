package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.leasing.remeasurement.policy.RemeasurementPolicyPolicies;
import com.acme.finance.leasing.remeasurement.policy.RemeasurementSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RemeasurementPreferenceFromSummaryBridge {
    private RemeasurementPreferenceFromSummaryBridge() {}

    public static Map<String, Double> summarizeRemeasurementSummariesForPreference(List<RemeasurementSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RemeasurementPreference> deriveRemeasurementPreferencesFromSummary(List<RemeasurementSummary> items) {
        List<RemeasurementPreference> out = new ArrayList<>();
        for (RemeasurementSummary item : items) {
            RemeasurementPreference derived = RemeasurementPreferences.newRemeasurementPreference(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignRemeasurementPreference(RemeasurementPreference item) {
        return RemeasurementPolicyPolicies.remeasurementPolicyWeight(8, true);
    }
}
