package com.acme.finance.revrec.deferral.audit;

import com.acme.finance.revrec.schedule.variance.ScheduleSlot;
import com.acme.finance.revrec.schedule.variance.ScheduleSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalDeferralScoreFromSlotBridge {
    private GlobalDeferralScoreFromSlotBridge() {}

    public static Map<String, Double> summarizeScheduleSlotsForScore(List<ScheduleSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduleSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalDeferralScore> deriveGlobalDeferralScoresFromSlot(List<ScheduleSlot> items) {
        List<GlobalDeferralScore> out = new ArrayList<>();
        for (ScheduleSlot item : items) {
            GlobalDeferralScore derived = GlobalDeferralScores.newGlobalDeferralScore(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double resolveGlobalDeferralScore(GlobalDeferralScore item) {
        return ScheduleSlotPolicies.scheduleSlotWeight(1, true);
    }
}
