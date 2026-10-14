package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.credit.collateral.target.SeasonalCollateralScore;
import com.acme.finance.credit.collateral.target.SeasonalCollateralScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyCovenantForecastFromScoreBridge {
    private LegacyCovenantForecastFromScoreBridge() {}

    public static Map<String, Double> summarizeSeasonalCollateralScoresForForecast(List<SeasonalCollateralScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalCollateralScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyCovenantForecast> deriveLegacyCovenantForecastsFromScore(List<SeasonalCollateralScore> items) {
        List<LegacyCovenantForecast> out = new ArrayList<>();
        for (SeasonalCollateralScore item : items) {
            LegacyCovenantForecast derived = LegacyCovenantForecasts.newLegacyCovenantForecast(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double deriveLegacyCovenantForecast(LegacyCovenantForecast item) {
        return SeasonalCollateralScorePolicies.seasonalCollateralScoreWeight(2, true);
    }
}
