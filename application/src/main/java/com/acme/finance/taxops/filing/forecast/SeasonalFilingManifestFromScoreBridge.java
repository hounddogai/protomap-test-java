package com.acme.finance.taxops.filing.forecast;

import com.acme.finance.taxops.withholding.checkpoint.WithholdingSchedulePolicies;
import com.acme.finance.taxops.withholding.checkpoint.WithholdingScore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalFilingManifestFromScoreBridge {
    private SeasonalFilingManifestFromScoreBridge() {}

    public static Map<String, Double> summarizeWithholdingScoresForManifest(List<WithholdingScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalFilingManifest> deriveSeasonalFilingManifestsFromScore(List<WithholdingScore> items) {
        List<SeasonalFilingManifest> out = new ArrayList<>();
        for (WithholdingScore item : items) {
            SeasonalFilingManifest derived = SeasonalFilingManifests.newSeasonalFilingManifest(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchSeasonalFilingManifest(SeasonalFilingManifest item) {
        return WithholdingSchedulePolicies.classifyWithholdingSchedule(item.projectedExposure());
    }
}
