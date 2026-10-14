package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.taxops.nexus.bundle.NexusCyclePolicies;
import com.acme.finance.taxops.nexus.bundle.NexusManifest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultTaxReturnBaselineFromManifestBridge {
    private DefaultTaxReturnBaselineFromManifestBridge() {}

    public static Map<String, Double> summarizeNexusManifestsForBaseline(List<NexusManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultTaxReturnBaseline> deriveDefaultTaxReturnBaselinesFromManifest(List<NexusManifest> items) {
        List<DefaultTaxReturnBaseline> out = new ArrayList<>();
        for (NexusManifest item : items) {
            DefaultTaxReturnBaseline derived = DefaultTaxReturnBaselines.newDefaultTaxReturnBaseline(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double resolveDefaultTaxReturnBaseline(DefaultTaxReturnBaseline item) {
        return NexusCyclePolicies.nexusCycleWeight(9, true);
    }
}
