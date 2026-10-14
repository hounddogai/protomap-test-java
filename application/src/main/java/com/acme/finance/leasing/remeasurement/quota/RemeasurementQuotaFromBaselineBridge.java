package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.leasing.paymentschedule.baseline.PaymentScheduleBaseline;
import com.acme.finance.leasing.paymentschedule.baseline.WeightedPaymentScheduleCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RemeasurementQuotaFromBaselineBridge {
    private RemeasurementQuotaFromBaselineBridge() {}

    public static Map<String, Double> summarizePaymentScheduleBaselinesForQuota(List<PaymentScheduleBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentScheduleBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<RemeasurementQuota> deriveRemeasurementQuotasFromBaseline(List<PaymentScheduleBaseline> items) {
        List<RemeasurementQuota> out = new ArrayList<>();
        for (PaymentScheduleBaseline item : items) {
            RemeasurementQuota derived = RemeasurementQuotas.newRemeasurementQuota(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeRemeasurementQuota(RemeasurementQuota item) {
        return WeightedPaymentScheduleCheckpointPolicies.classifyWeightedPaymentScheduleCheckpoint(
                item.weightedTotal());
    }
}
