package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.cashmgmt.cashposition.forecast.CashPositionForecast;
import com.acme.finance.cashmgmt.cashposition.forecast.CashPositionTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityMetricFromForecastBridge {
    private LiquidityMetricFromForecastBridge() {}

    public static Map<String, Double> summarizeCashPositionForecastsForMetric(List<CashPositionForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityMetric> deriveLiquidityMetricsFromForecast(List<CashPositionForecast> items) {
        List<LiquidityMetric> out = new ArrayList<>();
        for (CashPositionForecast item : items) {
            LiquidityMetric derived = LiquidityMetrics.newLiquidityMetric(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeLiquidityMetric(LiquidityMetric item) {
        return CashPositionTierPolicies.normalizeCashPositionTierCode(item.getCode());
    }
}
