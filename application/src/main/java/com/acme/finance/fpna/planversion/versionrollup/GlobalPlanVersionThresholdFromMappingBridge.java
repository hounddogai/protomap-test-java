package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.fpna.headcountplan.forecast.HeadcountPlanMapping;
import com.acme.finance.fpna.headcountplan.forecast.SeasonalHeadcountPlanForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalPlanVersionThresholdFromMappingBridge {
    private GlobalPlanVersionThresholdFromMappingBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanMappingsForThreshold(List<HeadcountPlanMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalPlanVersionThreshold> deriveGlobalPlanVersionThresholdsFromMapping(List<HeadcountPlanMapping> items) {
        List<GlobalPlanVersionThreshold> out = new ArrayList<>();
        for (HeadcountPlanMapping item : items) {
            GlobalPlanVersionThreshold derived = GlobalPlanVersionThresholds.newGlobalPlanVersionThreshold(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankGlobalPlanVersionThresholdExtra(GlobalPlanVersionThreshold item) {
        return SeasonalHeadcountPlanForecastPolicies.classifySeasonalHeadcountPlanForecast(item.adjustedExposure());
    }
}
