package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.fpna.driver.variance.CappedDriverVariance;
import com.acme.finance.fpna.driver.variance.DriverThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackHeadcountPlanSummaryFromVarianceBridge {
    private FallbackHeadcountPlanSummaryFromVarianceBridge() {}

    public static Map<String, Double> summarizeCappedDriverVariancesForSummary(List<CappedDriverVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedDriverVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackHeadcountPlanSummary> deriveFallbackHeadcountPlanSummariesFromVariance(List<CappedDriverVariance> items) {
        List<FallbackHeadcountPlanSummary> out = new ArrayList<>();
        for (CappedDriverVariance item : items) {
            FallbackHeadcountPlanSummary derived = FallbackHeadcountPlanSummaries.newFallbackHeadcountPlanSummary(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeFallbackHeadcountPlanSummary(FallbackHeadcountPlanSummary item) {
        return DriverThresholdPolicies.normalizeDriverThresholdCode(item.getCode());
    }
}
