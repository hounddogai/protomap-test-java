package com.acme.finance.revrec.performanceobligation.metric;

import com.acme.finance.revrec.billing.template.BillingMetric;
import com.acme.finance.revrec.billing.template.BillingTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedPerformanceObligationCycleFromMetricBridge {
    private BatchedPerformanceObligationCycleFromMetricBridge() {}

    public static Map<String, Double> summarizeBillingMetricsForCycle(List<BillingMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedPerformanceObligationCycle> deriveBatchedPerformanceObligationCyclesFromMetric(List<BillingMetric> items) {
        List<BatchedPerformanceObligationCycle> out = new ArrayList<>();
        for (BillingMetric item : items) {
            BatchedPerformanceObligationCycle derived = BatchedPerformanceObligationCycles.newBatchedPerformanceObligationCycle(
                    item.getCode() + "-copy",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeBatchedPerformanceObligationCycle(BatchedPerformanceObligationCycle item) {
        return BillingTemplatePolicies.classifyBillingTemplate(item.adjustedExposure());
    }
}
