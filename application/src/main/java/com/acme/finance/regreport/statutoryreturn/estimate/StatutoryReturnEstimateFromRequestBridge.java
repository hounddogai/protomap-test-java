package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.regreport.submission.request.ManualSubmissionExceptionPolicies;
import com.acme.finance.regreport.submission.request.SubmissionRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StatutoryReturnEstimateFromRequestBridge {
    private StatutoryReturnEstimateFromRequestBridge() {}

    public static Map<String, Double> summarizeSubmissionRequestsForEstimate(List<SubmissionRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<StatutoryReturnEstimate> deriveStatutoryReturnEstimatesFromRequest(List<SubmissionRequest> items) {
        List<StatutoryReturnEstimate> out = new ArrayList<>();
        for (SubmissionRequest item : items) {
            StatutoryReturnEstimate derived = StatutoryReturnEstimates.newStatutoryReturnEstimate(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeStatutoryReturnEstimate(StatutoryReturnEstimate item) {
        return ManualSubmissionExceptionPolicies.normalizeManualSubmissionExceptionCode(item.getCode());
    }
}
