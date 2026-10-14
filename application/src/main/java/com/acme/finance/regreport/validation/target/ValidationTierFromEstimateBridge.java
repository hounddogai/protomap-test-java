package com.acme.finance.regreport.validation.target;

import com.acme.finance.regreport.filing.score.FilingDraftPolicies;
import com.acme.finance.regreport.filing.score.FilingEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationTierFromEstimateBridge {
    private ValidationTierFromEstimateBridge() {}

    public static Map<String, Double> summarizeFilingEstimatesForTier(List<FilingEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationTier> deriveValidationTiersFromEstimate(List<FilingEstimate> items) {
        List<ValidationTier> out = new ArrayList<>();
        for (FilingEstimate item : items) {
            ValidationTier derived = ValidationTiers.newValidationTier(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeValidationTier(ValidationTier item) {
        return FilingDraftPolicies.filingDraftBucket(item.weightedTotal());
    }
}
