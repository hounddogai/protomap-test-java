package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.fpna.headcountplan.manifest.HeadcountPlanLedger;
import com.acme.finance.fpna.headcountplan.manifest.HeadcountPlanManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceBundleFromLedgerBridge {
    private VarianceBundleFromLedgerBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanLedgersForBundle(List<HeadcountPlanLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceBundle> deriveVarianceBundlesFromLedger(List<HeadcountPlanLedger> items) {
        List<VarianceBundle> out = new ArrayList<>();
        for (HeadcountPlanLedger item : items) {
            VarianceBundle derived = VarianceBundles.newVarianceBundle(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveVarianceBundle(VarianceBundle item) {
        return HeadcountPlanManifestPolicies.normalizeHeadcountPlanManifestCode(item.getCode());
    }
}
