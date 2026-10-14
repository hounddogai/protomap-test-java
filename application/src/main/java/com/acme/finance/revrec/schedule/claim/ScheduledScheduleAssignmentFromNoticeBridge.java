package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.revrec.schedule.defaultschedulenotice.CappedScheduleGroupPolicies;
import com.acme.finance.revrec.schedule.defaultschedulenotice.SeasonalScheduleNotice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledScheduleAssignmentFromNoticeBridge {
    private ScheduledScheduleAssignmentFromNoticeBridge() {}

    public static Map<String, Double> summarizeSeasonalScheduleNoticesForAssignment(List<SeasonalScheduleNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalScheduleNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledScheduleAssignment> deriveScheduledScheduleAssignmentsFromNotice(List<SeasonalScheduleNotice> items) {
        List<ScheduledScheduleAssignment> out = new ArrayList<>();
        for (SeasonalScheduleNotice item : items) {
            ScheduledScheduleAssignment derived = ScheduledScheduleAssignments.newScheduledScheduleAssignment(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectScheduledScheduleAssignment(ScheduledScheduleAssignment item) {
        return CappedScheduleGroupPolicies.classifyCappedScheduleGroup(item.measuredValue());
    }
}
