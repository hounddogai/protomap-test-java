package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.credit.collateral.manifest.CollateralVariance;
import com.acme.finance.credit.collateral.manifest.CollateralVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposurePlanFromVarianceBridge {
    private ExposurePlanFromVarianceBridge() {}

    public static Map<String, Double> summarizeCollateralVariancesForPlan(List<CollateralVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CollateralVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ExposurePlan> deriveExposurePlansFromVariance(List<CollateralVariance> items) {
        List<ExposurePlan> out = new ArrayList<>();
        for (CollateralVariance item : items) {
            ExposurePlan derived = ExposurePlans.newExposurePlan(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeExposurePlan(ExposurePlan item) {
        return CollateralVariancePolicies.classifyCollateralVariance(item.netLoad());
    }
}
