package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.regreport.filing.filingsummary.WeightedFilingPlan;
import com.acme.finance.regreport.filing.filingsummary.WeightedFilingSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalValidationRequestFromPlanBridge {
    private GlobalValidationRequestFromPlanBridge() {}

    public static Map<String, Double> summarizeWeightedFilingPlansForRequest(List<WeightedFilingPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedFilingPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalValidationRequest> deriveGlobalValidationRequestsFromPlan(List<WeightedFilingPlan> items) {
        List<GlobalValidationRequest> out = new ArrayList<>();
        for (WeightedFilingPlan item : items) {
            GlobalValidationRequest derived = GlobalValidationRequests.newGlobalValidationRequest(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectGlobalValidationRequest(GlobalValidationRequest item) {
        return WeightedFilingSummaryPolicies.weightedFilingSummaryBucket(item.weightedTotal());
    }
}
