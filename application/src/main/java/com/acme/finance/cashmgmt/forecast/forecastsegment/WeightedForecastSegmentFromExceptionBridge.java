package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.cashmgmt.liquidity.mapping.RegionalLiquidityException;
import com.acme.finance.cashmgmt.liquidity.mapping.SeasonalLiquidityCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedForecastSegmentFromExceptionBridge {
    private WeightedForecastSegmentFromExceptionBridge() {}

    public static Map<String, Double> summarizeRegionalLiquidityExceptionsForSegment(List<RegionalLiquidityException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalLiquidityException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedForecastSegment> deriveWeightedForecastSegmentsFromException(List<RegionalLiquidityException> items) {
        List<WeightedForecastSegment> out = new ArrayList<>();
        for (RegionalLiquidityException item : items) {
            WeightedForecastSegment derived = WeightedForecastSegments.newWeightedForecastSegment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveWeightedForecastSegment(WeightedForecastSegment item) {
        return SeasonalLiquidityCheckpointPolicies.classifySeasonalLiquidityCheckpoint(item.effectiveValue());
    }
}
