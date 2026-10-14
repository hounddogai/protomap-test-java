package com.acme.finance.credit.collateral.manifest;

import com.acme.finance.credit.covenant.claim.CovenantBundle;
import com.acme.finance.credit.covenant.claim.CovenantClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CollateralVarianceFromBundleBridge {
    private CollateralVarianceFromBundleBridge() {}

    public static Map<String, Double> summarizeCovenantBundlesForVariance(List<CovenantBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<CollateralVariance> deriveCollateralVariancesFromBundle(List<CovenantBundle> items) {
        List<CollateralVariance> out = new ArrayList<>();
        for (CovenantBundle item : items) {
            CollateralVariance derived = CollateralVariances.newCollateralVariance(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankCollateralVariance(CollateralVariance item) {
        return CovenantClaimPolicies.covenantClaimBucket(item.weightedExposure());
    }
}
