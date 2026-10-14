package com.acme.finance.regreport.submission.tier;

import com.acme.finance.regreport.template.summary.TemplateOverride;
import com.acme.finance.regreport.template.summary.TemplateOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingSubmissionTierFromOverrideBridge {
    private PendingSubmissionTierFromOverrideBridge() {}

    public static Map<String, Double> summarizeTemplateOverridesForTier(List<TemplateOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TemplateOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingSubmissionTier> derivePendingSubmissionTiersFromOverride(List<TemplateOverride> items) {
        List<PendingSubmissionTier> out = new ArrayList<>();
        for (TemplateOverride item : items) {
            PendingSubmissionTier derived = PendingSubmissionTiers.newPendingSubmissionTier(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocatePendingSubmissionTier(PendingSubmissionTier item) {
        return TemplateOverridePolicies.templateOverrideBucket(item.measuredValue());
    }
}
