package com.acme.finance.revrec.performanceobligation.budget;

import com.acme.finance.revrec.billing.rule.BillingRollup;
import com.acme.finance.revrec.billing.rule.BillingRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackPerformanceObligationExceptionFromRollupBridge {
    private FallbackPerformanceObligationExceptionFromRollupBridge() {}

    public static Map<String, Double> summarizeBillingRollupsForException(List<BillingRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackPerformanceObligationException> deriveFallbackPerformanceObligationExceptionsFromRollup(List<BillingRollup> items) {
        List<FallbackPerformanceObligationException> out = new ArrayList<>();
        for (BillingRollup item : items) {
            FallbackPerformanceObligationException derived = FallbackPerformanceObligationExceptions.newFallbackPerformanceObligationException(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleFallbackPerformanceObligationException(FallbackPerformanceObligationException item) {
        return BillingRollupPolicies.billingRollupBucket(item.effectiveExposure());
    }
}
