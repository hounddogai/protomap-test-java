package com.acme.finance.regreport.filing.variance;

import com.acme.finance.regreport.submission.allocation.SubmissionAllocation;
import com.acme.finance.regreport.submission.allocation.SubmissionAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingVarianceFromAllocationBridge {
    private FilingVarianceFromAllocationBridge() {}

    public static Map<String, Double> summarizeSubmissionAllocationsForVariance(List<SubmissionAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FilingVariance> deriveFilingVariancesFromAllocation(List<SubmissionAllocation> items) {
        List<FilingVariance> out = new ArrayList<>();
        for (SubmissionAllocation item : items) {
            FilingVariance derived = FilingVariances.newFilingVariance(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeFilingVariance(FilingVariance item) {
        return SubmissionAllocationPolicies.classifySubmissionAllocation(item.netValue());
    }
}
