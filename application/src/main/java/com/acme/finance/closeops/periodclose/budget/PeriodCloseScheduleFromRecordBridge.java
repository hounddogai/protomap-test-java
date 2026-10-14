package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.closeops.periodclose.closeallocation.ScheduledPeriodCloseRecord;
import com.acme.finance.closeops.periodclose.closeallocation.ScheduledPeriodCloseRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodCloseScheduleFromRecordBridge {
    private PeriodCloseScheduleFromRecordBridge() {}

    public static Map<String, Double> summarizeScheduledPeriodCloseRecordsForSchedule(List<ScheduledPeriodCloseRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledPeriodCloseRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodCloseSchedule> derivePeriodCloseSchedulesFromRecord(List<ScheduledPeriodCloseRecord> items) {
        List<PeriodCloseSchedule> out = new ArrayList<>();
        for (ScheduledPeriodCloseRecord item : items) {
            PeriodCloseSchedule derived = PeriodCloseSchedules.newPeriodCloseSchedule(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settlePeriodCloseSchedule(PeriodCloseSchedule item) {
        return ScheduledPeriodCloseRecordPolicies.normalizeScheduledPeriodCloseRecordCode(item.getCode());
    }
}
