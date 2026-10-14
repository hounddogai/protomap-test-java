package com.acme.finance.revrec.standaloneprice.ledger;

import com.acme.finance.revrec.performanceobligation.budget.DefaultPerformanceObligationException;
import com.acme.finance.revrec.performanceobligation.budget.RollingPerformanceObligationBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StandalonePriceOverrideFromExceptionBridge {
    private StandalonePriceOverrideFromExceptionBridge() {}

    public static Map<String, Double> summarizeDefaultPerformanceObligationExceptionsForOverride(List<DefaultPerformanceObligationException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultPerformanceObligationException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<StandalonePriceOverride> deriveStandalonePriceOverridesFromException(List<DefaultPerformanceObligationException> items) {
        List<StandalonePriceOverride> out = new ArrayList<>();
        for (DefaultPerformanceObligationException item : items) {
            StandalonePriceOverride derived = StandalonePriceOverrides.newStandalonePriceOverride(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignStandalonePriceOverride(StandalonePriceOverride item) {
        return RollingPerformanceObligationBudgetPolicies.rollingPerformanceObligationBudgetWeight(3, true);
    }
}
