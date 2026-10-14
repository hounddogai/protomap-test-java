package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.revrec.performanceobligation.segment.PerformanceObligationBudgetPolicies;
import com.acme.finance.revrec.performanceobligation.segment.PerformanceObligationSegment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduleAgreementFromSegmentBridge {
    private ScheduleAgreementFromSegmentBridge() {}

    public static Map<String, Double> summarizePerformanceObligationSegmentsForAgreement(List<PerformanceObligationSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PerformanceObligationSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduleAgreement> deriveScheduleAgreementsFromSegment(List<PerformanceObligationSegment> items) {
        List<ScheduleAgreement> out = new ArrayList<>();
        for (PerformanceObligationSegment item : items) {
            ScheduleAgreement derived = ScheduleAgreements.newScheduleAgreement(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveScheduleAgreement(ScheduleAgreement item) {
        return PerformanceObligationBudgetPolicies.performanceObligationBudgetBucket(item.weightedExposure());
    }
}
