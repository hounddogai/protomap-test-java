package com.acme.finance.credit.exposure.group;

import com.acme.finance.credit.rating.window.PrimaryRatingWindowPolicies;
import com.acme.finance.credit.rating.window.RatingPlan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposurePolicyFromPlanBridge {
    private ExposurePolicyFromPlanBridge() {}

    public static Map<String, Double> summarizeRatingPlansForPolicy(List<RatingPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RatingPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ExposurePolicy> deriveExposurePoliciesFromPlan(List<RatingPlan> items) {
        List<ExposurePolicy> out = new ArrayList<>();
        for (RatingPlan item : items) {
            ExposurePolicy derived = ExposurePolicies.newExposurePolicy(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreExposurePolicy(ExposurePolicy item) {
        return PrimaryRatingWindowPolicies.classifyPrimaryRatingWindow(item.adjustedTotal());
    }
}
