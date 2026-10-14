package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.regreport.template.estimate.AdaptiveTemplateEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryFilingExceptionFromEstimateBridge {
    private PrimaryFilingExceptionFromEstimateBridge() {}

    public static Map<String, Double> summarizeAdaptiveTemplateEstimatesForException(List<AdaptiveTemplateEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveTemplateEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryFilingException> derivePrimaryFilingExceptionsFromEstimate(List<AdaptiveTemplateEstimate> items) {
        List<PrimaryFilingException> out = new ArrayList<>();
        for (AdaptiveTemplateEstimate item : items) {
            PrimaryFilingException derived = PrimaryFilingExceptions.newPrimaryFilingException(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }
}
