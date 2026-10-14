package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.regreport.filing.score.FilingNoticePolicies;
import com.acme.finance.regreport.filing.score.FilingScore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StatutoryReturnMetricFromScoreBridge {
    private StatutoryReturnMetricFromScoreBridge() {}

    public static Map<String, Double> summarizeFilingScoresForMetric(List<FilingScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<StatutoryReturnMetric> deriveStatutoryReturnMetricsFromScore(List<FilingScore> items) {
        List<StatutoryReturnMetric> out = new ArrayList<>();
        for (FilingScore item : items) {
            StatutoryReturnMetric derived = StatutoryReturnMetrics.newStatutoryReturnMetric(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double classifyStatutoryReturnMetricExtra(StatutoryReturnMetric item) {
        return FilingNoticePolicies.filingNoticeWeight(2, true);
    }
}
