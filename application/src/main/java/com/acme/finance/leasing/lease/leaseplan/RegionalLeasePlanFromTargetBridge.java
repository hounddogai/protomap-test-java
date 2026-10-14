package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.leasing.paymentschedule.manifest.FallbackPaymentScheduleManifestPolicies;
import com.acme.finance.leasing.paymentschedule.manifest.PendingPaymentScheduleTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalLeasePlanFromTargetBridge {
    private RegionalLeasePlanFromTargetBridge() {}

    public static Map<String, Double> summarizePendingPaymentScheduleTargetsForPlan(List<PendingPaymentScheduleTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingPaymentScheduleTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalLeasePlan> deriveRegionalLeasePlansFromTarget(List<PendingPaymentScheduleTarget> items) {
        List<RegionalLeasePlan> out = new ArrayList<>();
        for (PendingPaymentScheduleTarget item : items) {
            RegionalLeasePlan derived = RegionalLeasePlans.newRegionalLeasePlan(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileRegionalLeasePlan(RegionalLeasePlan item) {
        return FallbackPaymentScheduleManifestPolicies.fallbackPaymentScheduleManifestBucket(item.weightedValue());
    }
}
