package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.leasing.lease.recorditem.ManualLeaseQuota;
import com.acme.finance.leasing.lease.recorditem.ManualLeaseQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveRightOfUseScheduleFromQuotaBridge {
    private AdaptiveRightOfUseScheduleFromQuotaBridge() {}

    public static Map<String, Double> summarizeManualLeaseQuotasForSchedule(List<ManualLeaseQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualLeaseQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveRightOfUseSchedule> deriveAdaptiveRightOfUseSchedulesFromQuota(List<ManualLeaseQuota> items) {
        List<AdaptiveRightOfUseSchedule> out = new ArrayList<>();
        for (ManualLeaseQuota item : items) {
            AdaptiveRightOfUseSchedule derived = AdaptiveRightOfUseSchedules.newAdaptiveRightOfUseSchedule(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileAdaptiveRightOfUseSchedule(AdaptiveRightOfUseSchedule item) {
        return ManualLeaseQuotaPolicies.manualLeaseQuotaWeight(1, true);
    }
}
