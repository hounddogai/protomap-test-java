package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.fpna.scenario.scenariobundle.LenientScenarioBundlePolicies;
import com.acme.finance.fpna.scenario.scenariobundle.RegionalScenarioBatch;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultHeadcountPlanClaimFromBatchBridge {
    private DefaultHeadcountPlanClaimFromBatchBridge() {}

    public static Map<String, Double> summarizeRegionalScenarioBatchesForClaim(List<RegionalScenarioBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalScenarioBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultHeadcountPlanClaim> deriveDefaultHeadcountPlanClaimsFromBatch(List<RegionalScenarioBatch> items) {
        List<DefaultHeadcountPlanClaim> out = new ArrayList<>();
        for (RegionalScenarioBatch item : items) {
            DefaultHeadcountPlanClaim derived = DefaultHeadcountPlanClaims.newDefaultHeadcountPlanClaim(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeDefaultHeadcountPlanClaim(DefaultHeadcountPlanClaim item) {
        return LenientScenarioBundlePolicies.lenientScenarioBundleWeight(6, true);
    }
}
