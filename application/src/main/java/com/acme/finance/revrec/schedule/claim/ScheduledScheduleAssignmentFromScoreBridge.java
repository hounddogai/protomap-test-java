package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.revrec.standaloneprice.score.StandalonePriceScore;
import com.acme.finance.revrec.standaloneprice.score.StandalonePriceScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledScheduleAssignmentFromScoreBridge {
    private ScheduledScheduleAssignmentFromScoreBridge() {}

    public static Map<String, Double> summarizeStandalonePriceScoresForAssignment(List<StandalonePriceScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledScheduleAssignment> deriveScheduledScheduleAssignmentsFromScore(List<StandalonePriceScore> items) {
        List<ScheduledScheduleAssignment> out = new ArrayList<>();
        for (StandalonePriceScore item : items) {
            ScheduledScheduleAssignment derived = ScheduledScheduleAssignments.newScheduledScheduleAssignment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planScheduledScheduleAssignment(ScheduledScheduleAssignment item) {
        return StandalonePriceScorePolicies.standalonePriceScoreBucket(item.measuredValue());
    }
}
