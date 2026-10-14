package com.acme.finance.revrec.schedule.schedulesummary;

import com.acme.finance.revrec.performanceobligation.obligationledger.PerformanceObligationReservation;
import com.acme.finance.revrec.performanceobligation.obligationledger.PerformanceObligationReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduleMappingFromReservationBridge {
    private ScheduleMappingFromReservationBridge() {}

    public static Map<String, Double> summarizePerformanceObligationReservationsForMapping(List<PerformanceObligationReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PerformanceObligationReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduleMapping> deriveScheduleMappingsFromReservation(List<PerformanceObligationReservation> items) {
        List<ScheduleMapping> out = new ArrayList<>();
        for (PerformanceObligationReservation item : items) {
            ScheduleMapping derived = ScheduleMappings.newScheduleMapping(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double computeScheduleMapping(ScheduleMapping item) {
        return PerformanceObligationReservationPolicies.performanceObligationReservationWeight(8, true);
    }
}
