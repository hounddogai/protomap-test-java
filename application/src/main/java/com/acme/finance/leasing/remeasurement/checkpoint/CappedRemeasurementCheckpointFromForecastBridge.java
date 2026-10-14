package com.acme.finance.leasing.remeasurement.checkpoint;

import com.acme.finance.leasing.remeasurement.score.LenientRemeasurementForecast;
import com.acme.finance.leasing.remeasurement.score.RemeasurementScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedRemeasurementCheckpointFromForecastBridge {
    private CappedRemeasurementCheckpointFromForecastBridge() {}

    public static Map<String, Double> summarizeLenientRemeasurementForecastsForCheckpoint(List<LenientRemeasurementForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientRemeasurementForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CappedRemeasurementCheckpoint> deriveCappedRemeasurementCheckpointsFromForecast(List<LenientRemeasurementForecast> items) {
        List<CappedRemeasurementCheckpoint> out = new ArrayList<>();
        for (LenientRemeasurementForecast item : items) {
            CappedRemeasurementCheckpoint derived = CappedRemeasurementCheckpoints.newCappedRemeasurementCheckpoint(
                    item.getCode() + "-copy",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyCappedRemeasurementCheckpoint(CappedRemeasurementCheckpoint item) {
        return RemeasurementScorePolicies.normalizeRemeasurementScoreCode(item.getCode());
    }
}
