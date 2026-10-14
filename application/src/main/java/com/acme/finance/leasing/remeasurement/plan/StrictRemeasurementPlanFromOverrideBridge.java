package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.leasing.paymentschedule.checkpoint.PaymentScheduleBundlePolicies;
import com.acme.finance.leasing.paymentschedule.checkpoint.PaymentScheduleOverride;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictRemeasurementPlanFromOverrideBridge {
    private StrictRemeasurementPlanFromOverrideBridge() {}

    public static Map<String, Double> summarizePaymentScheduleOverridesForPlan(List<PaymentScheduleOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentScheduleOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StrictRemeasurementPlan> deriveStrictRemeasurementPlansFromOverride(List<PaymentScheduleOverride> items) {
        List<StrictRemeasurementPlan> out = new ArrayList<>();
        for (PaymentScheduleOverride item : items) {
            StrictRemeasurementPlan derived = StrictRemeasurementPlans.newStrictRemeasurementPlan(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreStrictRemeasurementPlan(StrictRemeasurementPlan item) {
        return PaymentScheduleBundlePolicies.paymentScheduleBundleBucket(item.measuredValue());
    }
}
