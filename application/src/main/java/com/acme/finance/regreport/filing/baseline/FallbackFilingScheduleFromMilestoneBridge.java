package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.regreport.filing.reservation.FilingMilestone;
import com.acme.finance.regreport.filing.reservation.PendingFilingReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackFilingScheduleFromMilestoneBridge {
    private FallbackFilingScheduleFromMilestoneBridge() {}

    public static Map<String, Double> summarizeFilingMilestonesForSchedule(List<FilingMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackFilingSchedule> deriveFallbackFilingSchedulesFromMilestone(List<FilingMilestone> items) {
        List<FallbackFilingSchedule> out = new ArrayList<>();
        for (FilingMilestone item : items) {
            FallbackFilingSchedule derived = FallbackFilingSchedules.newFallbackFilingSchedule(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleFallbackFilingSchedule(FallbackFilingSchedule item) {
        return PendingFilingReservationPolicies.pendingFilingReservationWeight(4, true);
    }
}
