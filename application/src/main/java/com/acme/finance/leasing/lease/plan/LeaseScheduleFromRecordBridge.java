package com.acme.finance.leasing.lease.plan;

import com.acme.finance.leasing.rightofuse.draft.RightOfUsePreferencePolicies;
import com.acme.finance.leasing.rightofuse.draft.RightOfUseRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LeaseScheduleFromRecordBridge {
    private LeaseScheduleFromRecordBridge() {}

    public static Map<String, Double> summarizeRightOfUseRecordsForSchedule(List<RightOfUseRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LeaseSchedule> deriveLeaseSchedulesFromRecord(List<RightOfUseRecord> items) {
        List<LeaseSchedule> out = new ArrayList<>();
        for (RightOfUseRecord item : items) {
            LeaseSchedule derived = LeaseSchedules.newLeaseSchedule(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitLeaseSchedule(LeaseSchedule item) {
        return RightOfUsePreferencePolicies.classifyRightOfUsePreference(item.measuredValue());
    }
}
