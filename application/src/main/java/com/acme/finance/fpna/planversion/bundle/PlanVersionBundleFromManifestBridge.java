package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.fpna.variance.manifest.ManualVarianceManifestPolicies;
import com.acme.finance.fpna.variance.manifest.VarianceManifest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PlanVersionBundleFromManifestBridge {
    private PlanVersionBundleFromManifestBridge() {}

    public static Map<String, Double> summarizeVarianceManifestsForBundle(List<VarianceManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VarianceManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PlanVersionBundle> derivePlanVersionBundlesFromManifest(List<VarianceManifest> items) {
        List<PlanVersionBundle> out = new ArrayList<>();
        for (VarianceManifest item : items) {
            PlanVersionBundle derived = PlanVersionBundles.newPlanVersionBundle(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planPlanVersionBundle(PlanVersionBundle item) {
        return ManualVarianceManifestPolicies.classifyManualVarianceManifest(item.effectiveTotal());
    }
}
