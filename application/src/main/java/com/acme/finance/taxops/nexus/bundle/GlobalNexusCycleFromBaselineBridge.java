package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.taxops.provision.metric.ProvisionBaseline;
import com.acme.finance.taxops.provision.metric.ProvisionBaselinePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalNexusCycleFromBaselineBridge {
    private GlobalNexusCycleFromBaselineBridge() {}

    public static Map<String, Double> summarizeProvisionBaselinesForCycle(List<ProvisionBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalNexusCycle> deriveGlobalNexusCyclesFromBaseline(List<ProvisionBaseline> items) {
        List<GlobalNexusCycle> out = new ArrayList<>();
        for (ProvisionBaseline item : items) {
            GlobalNexusCycle derived = GlobalNexusCycles.newGlobalNexusCycle(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyGlobalNexusCycleExtra(GlobalNexusCycle item) {
        return ProvisionBaselinePolicies.classifyProvisionBaseline(item.projectedVolume());
    }
}
