package com.acme.finance.fpna.driver.tier;

import com.acme.finance.fpna.driver.cycle.DriverCycle;
import com.acme.finance.fpna.driver.cycle.DriverCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DriverManifestFromCycleBridge {
    private DriverManifestFromCycleBridge() {}

    public static Map<String, Double> summarizeDriverCyclesForManifest(List<DriverCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DriverCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<DriverManifest> deriveDriverManifestsFromCycle(List<DriverCycle> items) {
        List<DriverManifest> out = new ArrayList<>();
        for (DriverCycle item : items) {
            DriverManifest derived = DriverManifests.newDriverManifest(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeDriverManifest(DriverManifest item) {
        return DriverCyclePolicies.classifyDriverCycle(item.effectiveValue());
    }
}
