package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.revrec.schedule.rule.CappedScheduleSummary;
import com.acme.finance.revrec.schedule.rule.CappedScheduleSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalScheduleNoticeFromSummaryBridge {
    private SeasonalScheduleNoticeFromSummaryBridge() {}

    public static Map<String, Double> summarizeCappedScheduleSummariesForNotice(List<CappedScheduleSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedScheduleSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalScheduleNotice> deriveSeasonalScheduleNoticesFromSummary(List<CappedScheduleSummary> items) {
        List<SeasonalScheduleNotice> out = new ArrayList<>();
        for (CappedScheduleSummary item : items) {
            SeasonalScheduleNotice derived = SeasonalScheduleNotices.newSeasonalScheduleNotice(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeSeasonalScheduleNotice(SeasonalScheduleNotice item) {
        return CappedScheduleSummaryPolicies.cappedScheduleSummaryBucket(item.weightedValue());
    }
}
