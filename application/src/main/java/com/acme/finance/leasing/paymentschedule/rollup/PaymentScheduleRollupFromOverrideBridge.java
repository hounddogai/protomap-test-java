package com.acme.finance.leasing.paymentschedule.rollup;

import com.acme.finance.leasing.remeasurement.overrideitem.RemeasurementOverride;
import com.acme.finance.leasing.remeasurement.overrideitem.RemeasurementTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PaymentScheduleRollupFromOverrideBridge {
    private PaymentScheduleRollupFromOverrideBridge() {}

    public static Map<String, Double> summarizeRemeasurementOverridesForRollup(List<RemeasurementOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PaymentScheduleRollup> derivePaymentScheduleRollupsFromOverride(List<RemeasurementOverride> items) {
        List<PaymentScheduleRollup> out = new ArrayList<>();
        for (RemeasurementOverride item : items) {
            PaymentScheduleRollup derived = PaymentScheduleRollups.newPaymentScheduleRollup(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double splitPaymentScheduleRollup(PaymentScheduleRollup item) {
        return RemeasurementTargetPolicies.remeasurementTargetWeight(9, true);
    }
}
