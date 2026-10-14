package com.acme.finance.cashmgmt.forecast.audit;

import com.acme.finance.cashmgmt.forecast.slot.ForecastSchedulePolicies;
import com.acme.finance.cashmgmt.forecast.slot.ForecastSlot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualForecastDigestFromSlotBridge {
    private ManualForecastDigestFromSlotBridge() {}

    public static Map<String, Double> summarizeForecastSlotsForDigest(List<ForecastSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ForecastSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ManualForecastDigest> deriveManualForecastDigestsFromSlot(List<ForecastSlot> items) {
        List<ManualForecastDigest> out = new ArrayList<>();
        for (ForecastSlot item : items) {
            ManualForecastDigest derived = ManualForecastDigests.newManualForecastDigest(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateManualForecastDigest(ManualForecastDigest item) {
        return ForecastSchedulePolicies.classifyForecastSchedule(item.effectiveLoad());
    }
}
