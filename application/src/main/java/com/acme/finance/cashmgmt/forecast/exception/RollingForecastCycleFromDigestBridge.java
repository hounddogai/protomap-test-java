package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.cashmgmt.pool.claim.RollingPoolDigest;
import com.acme.finance.cashmgmt.pool.claim.RollingPoolDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingForecastCycleFromDigestBridge {
    private RollingForecastCycleFromDigestBridge() {}

    public static Map<String, Double> summarizeRollingPoolDigestsForCycle(List<RollingPoolDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingPoolDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<RollingForecastCycle> deriveRollingForecastCyclesFromDigest(List<RollingPoolDigest> items) {
        List<RollingForecastCycle> out = new ArrayList<>();
        for (RollingPoolDigest item : items) {
            RollingForecastCycle derived = RollingForecastCycles.newRollingForecastCycle(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignRollingForecastCycle(RollingForecastCycle item) {
        return RollingPoolDigestPolicies.classifyRollingPoolDigest(item.measuredValue());
    }
}
