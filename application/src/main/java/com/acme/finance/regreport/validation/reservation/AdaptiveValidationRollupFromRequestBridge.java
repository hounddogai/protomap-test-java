package com.acme.finance.regreport.validation.reservation;

import com.acme.finance.regreport.validation.validationrequest.GlobalValidationRequest;
import com.acme.finance.regreport.validation.validationrequest.ValidationAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveValidationRollupFromRequestBridge {
    private AdaptiveValidationRollupFromRequestBridge() {}

    public static Map<String, Double> summarizeGlobalValidationRequestsForRollup(List<GlobalValidationRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalValidationRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveValidationRollup> deriveAdaptiveValidationRollupsFromRequest(List<GlobalValidationRequest> items) {
        List<AdaptiveValidationRollup> out = new ArrayList<>();
        for (GlobalValidationRequest item : items) {
            AdaptiveValidationRollup derived = AdaptiveValidationRollups.newAdaptiveValidationRollup(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignAdaptiveValidationRollup(AdaptiveValidationRollup item) {
        return ValidationAllocationPolicies.validationAllocationWeight(4, true);
    }
}
