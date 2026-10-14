package com.acme.finance.leasing.renewal.window;

import com.acme.finance.leasing.remeasurement.window.CappedRemeasurementSchedule;
import com.acme.finance.leasing.remeasurement.window.RemeasurementWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalMappingFromScheduleBridge {
    private RenewalMappingFromScheduleBridge() {}

    public static Map<String, Double> summarizeCappedRemeasurementSchedulesForMapping(List<CappedRemeasurementSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedRemeasurementSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalMapping> deriveRenewalMappingsFromSchedule(List<CappedRemeasurementSchedule> items) {
        List<RenewalMapping> out = new ArrayList<>();
        for (CappedRemeasurementSchedule item : items) {
            RenewalMapping derived = RenewalMappings.newRenewalMapping(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double matchRenewalMapping(RenewalMapping item) {
        return RemeasurementWindowPolicies.remeasurementWindowWeight(1, true);
    }
}
