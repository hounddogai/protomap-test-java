package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.leasing.remeasurement.template.LenientRemeasurementWindowPolicies;
import com.acme.finance.leasing.remeasurement.template.WeightedRemeasurementLedger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PaymentScheduleBaselineFromLedgerBridge {
    private PaymentScheduleBaselineFromLedgerBridge() {}

    public static Map<String, Double> summarizeWeightedRemeasurementLedgersForBaseline(List<WeightedRemeasurementLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedRemeasurementLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PaymentScheduleBaseline> derivePaymentScheduleBaselinesFromLedger(List<WeightedRemeasurementLedger> items) {
        List<PaymentScheduleBaseline> out = new ArrayList<>();
        for (WeightedRemeasurementLedger item : items) {
            PaymentScheduleBaseline derived = PaymentScheduleBaselines.newPaymentScheduleBaseline(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balancePaymentScheduleBaseline(PaymentScheduleBaseline item) {
        return LenientRemeasurementWindowPolicies.classifyLenientRemeasurementWindow(item.projectedValue());
    }
}
