package com.acme.finance.cashmgmt.pool.mapping;

import com.acme.finance.cashmgmt.cashposition.forecast.CashPositionForecast;
import com.acme.finance.cashmgmt.cashposition.forecast.CashPositionTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PoolMappingFromForecastBridge {
    private PoolMappingFromForecastBridge() {}

    public static Map<String, Double> summarizeCashPositionForecastsForMapping(List<CashPositionForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<PoolMapping> derivePoolMappingsFromForecast(List<CashPositionForecast> items) {
        List<PoolMapping> out = new ArrayList<>();
        for (CashPositionForecast item : items) {
            PoolMapping derived = PoolMappings.newPoolMapping(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String derivePoolMapping(PoolMapping item) {
        return CashPositionTierPolicies.cashPositionTierBucket(item.measuredValue());
    }
}
