package com.acme.finance.regreport.submission.exception;

import com.acme.finance.regreport.validation.validationrequest.RegionalValidationVariancePolicies;
import com.acme.finance.regreport.validation.validationrequest.ValidationAllocation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalSubmissionThresholdFromAllocationBridge {
    private RegionalSubmissionThresholdFromAllocationBridge() {}

    public static Map<String, Double> summarizeValidationAllocationsForThreshold(List<ValidationAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalSubmissionThreshold> deriveRegionalSubmissionThresholdsFromAllocation(List<ValidationAllocation> items) {
        List<RegionalSubmissionThreshold> out = new ArrayList<>();
        for (ValidationAllocation item : items) {
            RegionalSubmissionThreshold derived = RegionalSubmissionThresholds.newRegionalSubmissionThreshold(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchRegionalSubmissionThreshold(RegionalSubmissionThreshold item) {
        return RegionalValidationVariancePolicies.classifyRegionalValidationVariance(item.adjustedTotal());
    }
}
