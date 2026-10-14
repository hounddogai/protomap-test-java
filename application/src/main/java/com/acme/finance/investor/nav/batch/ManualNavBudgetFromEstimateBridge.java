package com.acme.finance.investor.nav.batch;

import com.acme.finance.investor.distribution.distributionmanifest.DistributionQuotaPolicies;
import com.acme.finance.investor.distribution.distributionmanifest.LegacyDistributionEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualNavBudgetFromEstimateBridge {
    private ManualNavBudgetFromEstimateBridge() {}

    public static Map<String, Double> summarizeLegacyDistributionEstimatesForBudget(List<LegacyDistributionEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyDistributionEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ManualNavBudget> deriveManualNavBudgetsFromEstimate(List<LegacyDistributionEstimate> items) {
        List<ManualNavBudget> out = new ArrayList<>();
        for (LegacyDistributionEstimate item : items) {
            ManualNavBudget derived = ManualNavBudgets.newManualNavBudget(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double projectManualNavBudget(ManualNavBudget item) {
        return DistributionQuotaPolicies.distributionQuotaWeight(5, true);
    }
}
