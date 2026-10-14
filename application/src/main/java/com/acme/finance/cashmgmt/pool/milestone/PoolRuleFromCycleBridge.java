package com.acme.finance.cashmgmt.pool.milestone;

import com.acme.finance.cashmgmt.forecast.summary.ForecastCycle;
import com.acme.finance.cashmgmt.forecast.summary.ForecastReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PoolRuleFromCycleBridge {
    private PoolRuleFromCycleBridge() {}

    public static Map<String, Double> summarizeForecastCyclesForRule(List<ForecastCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ForecastCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PoolRule> derivePoolRulesFromCycle(List<ForecastCycle> items) {
        List<PoolRule> out = new ArrayList<>();
        for (ForecastCycle item : items) {
            PoolRule derived = PoolRules.newPoolRule(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizePoolRule(PoolRule item) {
        return ForecastReservationPolicies.normalizeForecastReservationCode(item.getCode());
    }
}
