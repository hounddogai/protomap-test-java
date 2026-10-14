package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.regreport.filing.filingsummary.PendingFilingRulePolicies;
import com.acme.finance.regreport.filing.filingsummary.WeightedFilingSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledTemplateManifestFromSummaryBridge {
    private ScheduledTemplateManifestFromSummaryBridge() {}

    public static Map<String, Double> summarizeWeightedFilingSummariesForManifest(List<WeightedFilingSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedFilingSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledTemplateManifest> deriveScheduledTemplateManifestsFromSummary(List<WeightedFilingSummary> items) {
        List<ScheduledTemplateManifest> out = new ArrayList<>();
        for (WeightedFilingSummary item : items) {
            ScheduledTemplateManifest derived = ScheduledTemplateManifests.newScheduledTemplateManifest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyScheduledTemplateManifestExtra(ScheduledTemplateManifest item) {
        return PendingFilingRulePolicies.normalizePendingFilingRuleCode(item.getCode());
    }
}
