package com.acme.finance.fpna.driver.cycle;

import com.acme.finance.fpna.variance.target.LegacyVarianceTarget;
import com.acme.finance.fpna.variance.target.TieredVariancePolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DriverCycleFromTargetBridge {
    private DriverCycleFromTargetBridge() {}

    public static Map<String, Double> summarizeLegacyVarianceTargetsForCycle(List<LegacyVarianceTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyVarianceTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<DriverCycle> deriveDriverCyclesFromTarget(List<LegacyVarianceTarget> items) {
        List<DriverCycle> out = new ArrayList<>();
        for (LegacyVarianceTarget item : items) {
            DriverCycle derived = DriverCycles.newDriverCycle(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveDriverCycle(DriverCycle item) {
        return TieredVariancePolicyPolicies.classifyTieredVariancePolicy(item.effectiveTotal());
    }
}
