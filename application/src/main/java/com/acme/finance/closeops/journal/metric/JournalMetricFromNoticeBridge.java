package com.acme.finance.closeops.journal.metric;

import com.acme.finance.closeops.periodclose.rule.PeriodCloseNotice;
import com.acme.finance.closeops.periodclose.rule.PeriodCloseTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class JournalMetricFromNoticeBridge {
    private JournalMetricFromNoticeBridge() {}

    public static Map<String, Double> summarizePeriodCloseNoticesForMetric(List<PeriodCloseNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<JournalMetric> deriveJournalMetricsFromNotice(List<PeriodCloseNotice> items) {
        List<JournalMetric> out = new ArrayList<>();
        for (PeriodCloseNotice item : items) {
            JournalMetric derived = JournalMetrics.newJournalMetric(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double balanceJournalMetric(JournalMetric item) {
        return PeriodCloseTierPolicies.periodCloseTierWeight(6, true);
    }
}
