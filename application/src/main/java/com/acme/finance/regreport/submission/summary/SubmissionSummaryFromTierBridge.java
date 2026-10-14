package com.acme.finance.regreport.submission.summary;

import com.acme.finance.regreport.template.manifest.FallbackTemplateManifestPolicies;
import com.acme.finance.regreport.template.manifest.RegionalTemplateTier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionSummaryFromTierBridge {
    private SubmissionSummaryFromTierBridge() {}

    public static Map<String, Double> summarizeRegionalTemplateTiersForSummary(List<RegionalTemplateTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalTemplateTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionSummary> deriveSubmissionSummariesFromTier(List<RegionalTemplateTier> items) {
        List<SubmissionSummary> out = new ArrayList<>();
        for (RegionalTemplateTier item : items) {
            SubmissionSummary derived = SubmissionSummaries.newSubmissionSummary(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeSubmissionSummary(SubmissionSummary item) {
        return FallbackTemplateManifestPolicies.classifyFallbackTemplateManifest(item.adjustedLoad());
    }
}
