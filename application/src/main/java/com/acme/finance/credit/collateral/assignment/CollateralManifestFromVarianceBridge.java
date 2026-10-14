package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.credit.covenant.target.CovenantTargetPolicies;
import com.acme.finance.credit.covenant.target.CovenantVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CollateralManifestFromVarianceBridge {
    private CollateralManifestFromVarianceBridge() {}

    public static Map<String, Double> summarizeCovenantVariancesForManifest(List<CovenantVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CollateralManifest> deriveCollateralManifestsFromVariance(List<CovenantVariance> items) {
        List<CollateralManifest> out = new ArrayList<>();
        for (CovenantVariance item : items) {
            CollateralManifest derived = CollateralManifests.newCollateralManifest(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceCollateralManifest(CollateralManifest item) {
        return CovenantTargetPolicies.classifyCovenantTarget(item.weightedLoad());
    }
}
