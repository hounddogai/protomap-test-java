package com.acme.finance.taxops.filing.segment;

import com.acme.finance.taxops.withholding.forecast.WithholdingForecast;
import com.acme.finance.taxops.withholding.forecast.WithholdingPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingProfileFromForecastBridge {
    private FilingProfileFromForecastBridge() {}

    public static Map<String, Double> summarizeWithholdingForecastsForProfile(List<WithholdingForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FilingProfile> deriveFilingProfilesFromForecast(List<WithholdingForecast> items) {
        List<FilingProfile> out = new ArrayList<>();
        for (WithholdingForecast item : items) {
            FilingProfile derived = FilingProfiles.newFilingProfile(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleFilingProfile(FilingProfile item) {
        return WithholdingPlanPolicies.normalizeWithholdingPlanCode(item.getCode());
    }
}
