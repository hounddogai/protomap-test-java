package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.fpna.driver.window.ManualDriverMetric;
import com.acme.finance.fpna.driver.window.StrictDriverWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalAllocationProfileFromMetricBridge {
    private RegionalAllocationProfileFromMetricBridge() {}

    public static Map<String, Double> summarizeManualDriverMetricsForProfile(List<ManualDriverMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualDriverMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalAllocationProfile> deriveRegionalAllocationProfilesFromMetric(List<ManualDriverMetric> items) {
        List<RegionalAllocationProfile> out = new ArrayList<>();
        for (ManualDriverMetric item : items) {
            RegionalAllocationProfile derived = RegionalAllocationProfiles.newRegionalAllocationProfile(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeRegionalAllocationProfile(RegionalAllocationProfile item) {
        return StrictDriverWindowPolicies.normalizeStrictDriverWindowCode(item.getCode());
    }
}
