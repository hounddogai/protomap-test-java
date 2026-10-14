package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.revrec.schedule.schedulenotice.DefaultScheduleMilestonePolicies;
import com.acme.finance.revrec.schedule.schedulenotice.ScheduleEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalDeferralBatchFromEntryBridge {
    private GlobalDeferralBatchFromEntryBridge() {}

    public static Map<String, Double> summarizeScheduleEntriesForBatch(List<ScheduleEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduleEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalDeferralBatch> deriveGlobalDeferralBatchesFromEntry(List<ScheduleEntry> items) {
        List<GlobalDeferralBatch> out = new ArrayList<>();
        for (ScheduleEntry item : items) {
            GlobalDeferralBatch derived = GlobalDeferralBatches.newGlobalDeferralBatch(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectGlobalDeferralBatch(GlobalDeferralBatch item) {
        return DefaultScheduleMilestonePolicies.normalizeDefaultScheduleMilestoneCode(item.getCode());
    }
}
