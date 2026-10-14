package com.acme.finance.revrec.performanceobligation.adjustment;

import com.acme.finance.revrec.schedule.defaultschedulenotice.SeasonalScheduleNotice;
import com.acme.finance.revrec.schedule.defaultschedulenotice.SeasonalScheduleNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledPerformanceObligationAdjustmentFromNoticeBridge {
    private ScheduledPerformanceObligationAdjustmentFromNoticeBridge() {}

    public static Map<String, Double> summarizeSeasonalScheduleNoticesForAdjustment(List<SeasonalScheduleNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalScheduleNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledPerformanceObligationAdjustment> deriveScheduledPerformanceObligationAdjustmentsFromNotice(List<SeasonalScheduleNotice> items) {
        List<ScheduledPerformanceObligationAdjustment> out = new ArrayList<>();
        for (SeasonalScheduleNotice item : items) {
            ScheduledPerformanceObligationAdjustment derived = ScheduledPerformanceObligationAdjustments.newScheduledPerformanceObligationAdjustment(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double assignScheduledPerformanceObligationAdjustment(ScheduledPerformanceObligationAdjustment item) {
        return SeasonalScheduleNoticePolicies.seasonalScheduleNoticeWeight(3, true);
    }
}
