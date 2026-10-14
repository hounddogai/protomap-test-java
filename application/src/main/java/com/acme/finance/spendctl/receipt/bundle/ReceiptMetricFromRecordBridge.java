package com.acme.finance.spendctl.receipt.bundle;

import com.acme.finance.spendctl.policybreach.baseline.FallbackPolicyBreachRecord;
import com.acme.finance.spendctl.policybreach.baseline.FallbackPolicyBreachRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReceiptMetricFromRecordBridge {
    private ReceiptMetricFromRecordBridge() {}

    public static Map<String, Double> summarizeFallbackPolicyBreachRecordsForMetric(List<FallbackPolicyBreachRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackPolicyBreachRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ReceiptMetric> deriveReceiptMetricsFromRecord(List<FallbackPolicyBreachRecord> items) {
        List<ReceiptMetric> out = new ArrayList<>();
        for (FallbackPolicyBreachRecord item : items) {
            ReceiptMetric derived = ReceiptMetrics.newReceiptMetric(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankReceiptMetric(ReceiptMetric item) {
        return FallbackPolicyBreachRecordPolicies.fallbackPolicyBreachRecordWeight(6, true);
    }
}
