package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.revrec.billing.budget.ScheduledBillingThreshold;
import com.acme.finance.revrec.billing.budget.ScheduledBillingThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyScheduleManifestFromThresholdBridge {
    private LegacyScheduleManifestFromThresholdBridge() {}

    public static Map<String, Double> summarizeScheduledBillingThresholdsForManifest(List<ScheduledBillingThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledBillingThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyScheduleManifest> deriveLegacyScheduleManifestsFromThreshold(List<ScheduledBillingThreshold> items) {
        List<LegacyScheduleManifest> out = new ArrayList<>();
        for (ScheduledBillingThreshold item : items) {
            LegacyScheduleManifest derived = LegacyScheduleManifests.newLegacyScheduleManifest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveLegacyScheduleManifest(LegacyScheduleManifest item) {
        return ScheduledBillingThresholdPolicies.classifyScheduledBillingThreshold(item.effectiveTotal());
    }
}
