package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.regreport.filing.summary.FilingRollupPolicies;
import com.acme.finance.regreport.filing.summary.FilingSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalValidationDigestFromSummaryBridge {
    private SeasonalValidationDigestFromSummaryBridge() {}

    public static Map<String, Double> summarizeFilingSummariesForDigest(List<FilingSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalValidationDigest> deriveSeasonalValidationDigestsFromSummary(List<FilingSummary> items) {
        List<SeasonalValidationDigest> out = new ArrayList<>();
        for (FilingSummary item : items) {
            SeasonalValidationDigest derived = SeasonalValidationDigests.newSeasonalValidationDigest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreSeasonalValidationDigest(SeasonalValidationDigest item) {
        return FilingRollupPolicies.filingRollupBucket(item.weightedVolume());
    }
}
