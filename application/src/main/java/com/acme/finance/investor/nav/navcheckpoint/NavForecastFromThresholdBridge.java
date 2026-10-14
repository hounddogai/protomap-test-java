package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.investor.commitment.commitmenttarget.SeasonalCommitmentThreshold;
import com.acme.finance.investor.commitment.commitmenttarget.SeasonalCommitmentThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NavForecastFromThresholdBridge {
    private NavForecastFromThresholdBridge() {}

    public static Map<String, Double> summarizeSeasonalCommitmentThresholdsForForecast(List<SeasonalCommitmentThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalCommitmentThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<NavForecast> deriveNavForecastsFromThreshold(List<SeasonalCommitmentThreshold> items) {
        List<NavForecast> out = new ArrayList<>();
        for (SeasonalCommitmentThreshold item : items) {
            NavForecast derived = NavForecasts.newNavForecast(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitNavForecast(NavForecast item) {
        return SeasonalCommitmentThresholdPolicies.normalizeSeasonalCommitmentThresholdCode(item.getCode());
    }
}
