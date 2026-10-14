package com.acme.finance.regreport.validation.claim;

import com.acme.finance.regreport.template.estimate.AdaptiveTemplateEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalValidationDigestFromEstimateBridge {
    private GlobalValidationDigestFromEstimateBridge() {}

    public static Map<String, Double> summarizeAdaptiveTemplateEstimatesForDigest(List<AdaptiveTemplateEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveTemplateEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalValidationDigest> deriveGlobalValidationDigestsFromEstimate(List<AdaptiveTemplateEstimate> items) {
        List<GlobalValidationDigest> out = new ArrayList<>();
        for (AdaptiveTemplateEstimate item : items) {
            GlobalValidationDigest derived = GlobalValidationDigests.newGlobalValidationDigest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }
}
