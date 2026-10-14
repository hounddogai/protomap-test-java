package com.acme.finance.spendctl.receipt.bundle;

import com.acme.finance.spendctl.receipt.baseline.LegacyReceiptReservation;
import com.acme.finance.spendctl.receipt.baseline.ReceiptSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReceiptMetricFromReservationBridge {
    private ReceiptMetricFromReservationBridge() {}

    public static Map<String, Double> summarizeLegacyReceiptReservationsForMetric(List<LegacyReceiptReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyReceiptReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ReceiptMetric> deriveReceiptMetricsFromReservation(List<LegacyReceiptReservation> items) {
        List<ReceiptMetric> out = new ArrayList<>();
        for (LegacyReceiptReservation item : items) {
            ReceiptMetric derived = ReceiptMetrics.newReceiptMetric(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyReceiptMetric(ReceiptMetric item) {
        return ReceiptSlotPolicies.receiptSlotBucket(item.weightedLoad());
    }
}
