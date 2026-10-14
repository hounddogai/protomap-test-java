package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.spendctl.purchasecard.cardmilestone.AdaptivePurchaseCardMilestonePolicies;
import com.acme.finance.spendctl.purchasecard.cardmilestone.ScheduledPurchaseCardSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryPurchaseCardScheduleFromSummaryBridge {
    private PrimaryPurchaseCardScheduleFromSummaryBridge() {}

    public static Map<String, Double> summarizeScheduledPurchaseCardSummariesForSchedule(List<ScheduledPurchaseCardSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledPurchaseCardSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryPurchaseCardSchedule> derivePrimaryPurchaseCardSchedulesFromSummary(List<ScheduledPurchaseCardSummary> items) {
        List<PrimaryPurchaseCardSchedule> out = new ArrayList<>();
        for (ScheduledPurchaseCardSummary item : items) {
            PrimaryPurchaseCardSchedule derived = PrimaryPurchaseCardSchedules.newPrimaryPurchaseCardSchedule(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balancePrimaryPurchaseCardSchedule(PrimaryPurchaseCardSchedule item) {
        return AdaptivePurchaseCardMilestonePolicies.normalizeAdaptivePurchaseCardMilestoneCode(item.getCode());
    }
}
