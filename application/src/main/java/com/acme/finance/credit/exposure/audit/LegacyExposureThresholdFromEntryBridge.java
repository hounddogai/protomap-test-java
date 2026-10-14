package com.acme.finance.credit.exposure.audit;

import com.acme.finance.credit.limitbreach.breachsnapshot.ManualLimitBreachSnapshotPolicies;
import com.acme.finance.credit.limitbreach.breachsnapshot.ScheduledLimitBreachEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyExposureThresholdFromEntryBridge {
    private LegacyExposureThresholdFromEntryBridge() {}

    public static Map<String, Double> summarizeScheduledLimitBreachEntriesForThreshold(List<ScheduledLimitBreachEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledLimitBreachEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyExposureThreshold> deriveLegacyExposureThresholdsFromEntry(List<ScheduledLimitBreachEntry> items) {
        List<LegacyExposureThreshold> out = new ArrayList<>();
        for (ScheduledLimitBreachEntry item : items) {
            LegacyExposureThreshold derived = LegacyExposureThresholds.newLegacyExposureThreshold(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateLegacyExposureThreshold(LegacyExposureThreshold item) {
        return ManualLimitBreachSnapshotPolicies.classifyManualLimitBreachSnapshot(item.netExposure());
    }
}
