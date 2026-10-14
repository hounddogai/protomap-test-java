package com.acme.finance.fpna.scenario.scenariobundle;

import com.acme.finance.fpna.scenario.recorditem.ScenarioPlanPolicies;
import com.acme.finance.fpna.scenario.recorditem.ScenarioReservation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalScenarioBatchFromReservationBridge {
    private RegionalScenarioBatchFromReservationBridge() {}

    public static Map<String, Double> summarizeScenarioReservationsForBatch(List<ScenarioReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalScenarioBatch> deriveRegionalScenarioBatchesFromReservation(List<ScenarioReservation> items) {
        List<RegionalScenarioBatch> out = new ArrayList<>();
        for (ScenarioReservation item : items) {
            RegionalScenarioBatch derived = RegionalScenarioBatches.newRegionalScenarioBatch(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeRegionalScenarioBatch(RegionalScenarioBatch item) {
        return ScenarioPlanPolicies.scenarioPlanBucket(item.projectedLoad());
    }
}
