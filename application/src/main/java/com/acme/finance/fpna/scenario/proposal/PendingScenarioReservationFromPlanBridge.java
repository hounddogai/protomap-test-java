package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.fpna.driver.plan.FallbackDriverTargetPolicies;
import com.acme.finance.fpna.driver.plan.StrictDriverPlan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingScenarioReservationFromPlanBridge {
    private PendingScenarioReservationFromPlanBridge() {}

    public static Map<String, Double> summarizeStrictDriverPlansForReservation(List<StrictDriverPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictDriverPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PendingScenarioReservation> derivePendingScenarioReservationsFromPlan(List<StrictDriverPlan> items) {
        List<PendingScenarioReservation> out = new ArrayList<>();
        for (StrictDriverPlan item : items) {
            PendingScenarioReservation derived = PendingScenarioReservations.newPendingScenarioReservation(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitPendingScenarioReservation(PendingScenarioReservation item) {
        return FallbackDriverTargetPolicies.classifyFallbackDriverTarget(item.projectedTotal());
    }
}
