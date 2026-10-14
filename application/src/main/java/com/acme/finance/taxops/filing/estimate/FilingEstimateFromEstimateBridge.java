package com.acme.finance.taxops.filing.estimate;

import com.acme.finance.taxops.withholding.slot.FallbackWithholdingExceptionPolicies;
import com.acme.finance.taxops.withholding.slot.WithholdingEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingEstimateFromEstimateBridge {
    private FilingEstimateFromEstimateBridge() {}

    public static Map<String, Double> summarizeWithholdingEstimatesForEstimate(List<WithholdingEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FilingEstimate> deriveFilingEstimatesFromEstimate(List<WithholdingEstimate> items) {
        List<FilingEstimate> out = new ArrayList<>();
        for (WithholdingEstimate item : items) {
            FilingEstimate derived = FilingEstimates.newFilingEstimate(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planFilingEstimate(FilingEstimate item) {
        return FallbackWithholdingExceptionPolicies.classifyFallbackWithholdingException(item.measuredValue());
    }
}
