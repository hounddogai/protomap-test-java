package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.leasing.paymentschedule.target.PaymentScheduleTarget;
import com.acme.finance.leasing.paymentschedule.target.PaymentScheduleTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredLeaseRollupFromTargetBridge {
    private TieredLeaseRollupFromTargetBridge() {}

    public static Map<String, Double> summarizePaymentScheduleTargetsForRollup(List<PaymentScheduleTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentScheduleTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TieredLeaseRollup> deriveTieredLeaseRollupsFromTarget(List<PaymentScheduleTarget> items) {
        List<TieredLeaseRollup> out = new ArrayList<>();
        for (PaymentScheduleTarget item : items) {
            TieredLeaseRollup derived = TieredLeaseRollups.newTieredLeaseRollup(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyTieredLeaseRollup(TieredLeaseRollup item) {
        return PaymentScheduleTargetPolicies.paymentScheduleTargetBucket(item.projectedTotal());
    }
}
