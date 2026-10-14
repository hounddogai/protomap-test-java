package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.revrec.billing.window.BillingPreferencePolicies;
import com.acme.finance.revrec.billing.window.BillingWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictPerformanceObligationPlanFromWindowBridge {
    private StrictPerformanceObligationPlanFromWindowBridge() {}

    public static Map<String, Double> summarizeBillingWindowsForPlan(List<BillingWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictPerformanceObligationPlan> deriveStrictPerformanceObligationPlansFromWindow(List<BillingWindow> items) {
        List<StrictPerformanceObligationPlan> out = new ArrayList<>();
        for (BillingWindow item : items) {
            StrictPerformanceObligationPlan derived = StrictPerformanceObligationPlans.newStrictPerformanceObligationPlan(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyStrictPerformanceObligationPlan(StrictPerformanceObligationPlan item) {
        return BillingPreferencePolicies.normalizeBillingPreferenceCode(item.getCode());
    }
}
