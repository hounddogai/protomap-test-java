package com.acme.finance.cashmgmt.pool.entry;

import com.acme.finance.cashmgmt.forecast.exception.ForecastVariance;
import com.acme.finance.cashmgmt.forecast.exception.ForecastVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredPoolNoticeFromVarianceBridge {
    private TieredPoolNoticeFromVarianceBridge() {}

    public static Map<String, Double> summarizeForecastVariancesForNotice(List<ForecastVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ForecastVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TieredPoolNotice> deriveTieredPoolNoticesFromVariance(List<ForecastVariance> items) {
        List<TieredPoolNotice> out = new ArrayList<>();
        for (ForecastVariance item : items) {
            TieredPoolNotice derived = TieredPoolNotices.newTieredPoolNotice(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeTieredPoolNotice(TieredPoolNotice item) {
        return ForecastVariancePolicies.normalizeForecastVarianceCode(item.getCode());
    }
}
