package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.revrec.deferral.tier.DeferralAdjustment;
import com.acme.finance.revrec.deferral.tier.ScheduledDeferralAdjustmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingDeferralAdjustmentFromAdjustmentBridge {
    private RollingDeferralAdjustmentFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeDeferralAdjustmentsForAdjustment(List<DeferralAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RollingDeferralAdjustment> deriveRollingDeferralAdjustmentsFromAdjustment(List<DeferralAdjustment> items) {
        List<RollingDeferralAdjustment> out = new ArrayList<>();
        for (DeferralAdjustment item : items) {
            RollingDeferralAdjustment derived = RollingDeferralAdjustments.newRollingDeferralAdjustment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveRollingDeferralAdjustment(RollingDeferralAdjustment item) {
        return ScheduledDeferralAdjustmentPolicies.scheduledDeferralAdjustmentBucket(item.weightedLoad());
    }
}
