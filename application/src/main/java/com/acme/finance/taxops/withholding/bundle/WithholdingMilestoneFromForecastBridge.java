package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.taxops.filing.forecast.FilingForecast;
import com.acme.finance.taxops.filing.forecast.SeasonalFilingManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingMilestoneFromForecastBridge {
    private WithholdingMilestoneFromForecastBridge() {}

    public static Map<String, Double> summarizeFilingForecastsForMilestone(List<FilingForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingMilestone> deriveWithholdingMilestonesFromForecast(List<FilingForecast> items) {
        List<WithholdingMilestone> out = new ArrayList<>();
        for (FilingForecast item : items) {
            WithholdingMilestone derived = WithholdingMilestones.newWithholdingMilestone(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateWithholdingMilestone(WithholdingMilestone item) {
        return SeasonalFilingManifestPolicies.seasonalFilingManifestBucket(item.measuredValue());
    }
}
